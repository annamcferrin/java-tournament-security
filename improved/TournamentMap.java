import java.io.*;
import java.util.*;
import org.nit.Team;

/**
 * This class contains the code for NIT Tournament Assignment.
 *
 * @version 1.0, 11/7/2025
 * @author Anna McFerrin
 */

public class TournamentMap {

    private static void populateMap(Map<String, Team> map, List<Team> list) {
        for (Team team : list) {
            if (map.containsKey(team.getName())) {
                System.out.println("Duplicate team found. Skipping.");
            } else {
                map.put(team.getName(), team);
            }
        }
    }

    private static void displayMenu() {
        System.out.println("Menu\n=====================\nd[isplay] all teams\nl[ookup] team details\nq[uit]");
    }

    private static void populateList(List<Team> teamList,
                                     String fileName) throws IOException {

        try (Scanner sc = new Scanner(new File(fileName))) {

            if (sc.hasNextLine()) {
                sc.nextLine(); // Skip CSV header
            }

            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                String[] fields = line.split(",", -1);

                if (fields.length != 7) {
                    System.out.println("Skipping invalid CSV row.");
                    continue;
                }

                try {
                    Team team = new Team(
                        fields[3],
                        fields[5],
                        fields[1],
                        fields[2],
                        fields[4],
                        fields[6]
                    );

                    teamList.add(team);

                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping invalid team data.");
                }
            }
        }
    }

    public static void main(String[] args) {

        List<Team> list = new ArrayList<>();

        try {
            populateList(list, "2025_NIT.csv");
        } catch (IOException e) {
            System.out.println("Unable to load tournament data.");
            return;
        }

        Map<String, Team> map = new HashMap<>();
        populateMap(map, list);

        Scanner sysin = new Scanner(System.in);
        String input = "";

        do {
            displayMenu();

            if (!sysin.hasNextLine()) {
                break;
            }

            input = sysin.nextLine().trim().toLowerCase();

            if (input.equals("d") || input.equals("display")) {
                System.out.print("[");

                for (Team team : list) {
                    System.out.print(team.getName());

                    if (team != list.get(list.size() - 1))
                        System.out.print(", ");
                }

                System.out.println("]\n");

            } else if (input.equals("l") || input.equals("lookup")) {
                System.out.println("Enter team name:");

                if (!sysin.hasNextLine()) {
                    break;
                }

                String teamName = sysin.nextLine().trim();

                if (teamName.isEmpty() || teamName.length() > 200) {
                    System.out.println("Invalid team name.");
                    continue;
                }

                for (Team team : list) {
                    if (team.getName().equals(teamName)) {
                        System.out.println(team.toString());
                    }
                }
            }

        } while (!input.equals("q"));

        System.out.println("Bye!");
        sysin.close();
    }
}