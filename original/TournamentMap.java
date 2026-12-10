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

    private static void readFile(String filename) throws IOException {
        FileInputStream fis = new FileInputStream(filename);
        Scanner sc = new Scanner(fis).useDelimiter(",");

        while (sc.hasNext())
            sc.next();

        sc.close();
    }

    private static void populateMap(Map<String, Team> map, List<Team> list) {
        for (Team team : list) {
            map.put(team.getName(), team);
            team.getSeed();
        }
    }

    private static void displayMenu() {
        System.out.println("Menu\n=====================\nd[isplay] all teams\nl[ookup] team details\nq[uit]");
    }

    private static void populateList(List<Team> teamList, String fileName)
            throws FileNotFoundException {

        FileInputStream fis = new FileInputStream(fileName);
        Scanner sc = new Scanner(fis);
        sc.useDelimiter(",|\n");

        while (sc.hasNext()) {
            String season = sc.next();
            String confShort = sc.next();
            String conference = sc.next();
            String name = sc.next();
            String coach = sc.next();
            String fullName = sc.next();
            String seed = sc.next();

            Team listOfTeams = new Team(name, fullName, confShort,
                    conference, coach, seed);

            teamList.add(listOfTeams);
        }

        teamList.remove(0);
        sc.close();
    }

    public static void main(String[] args) throws IOException {
        readFile("2025_NIT.csv");

        List<Team> list = new ArrayList<Team>();
        populateList(list, "2025_NIT.csv");

        Map<String, Team> map = new HashMap<>();
        populateMap(map, list);

        Scanner sysin = new Scanner(System.in);
        String input = "";

        do {
            displayMenu();
            input = sysin.nextLine();

            if (input.startsWith("d")) {
                System.out.print("[");

                for (Team team : list) {
                    System.out.print(team.getName());

                    if (team != list.get(list.size() - 1))
                        System.out.print(", ");
                }

                System.out.println("]\n");

            } else if (input.startsWith("l")) {
                System.out.println("Enter team name:");
                String teamName = sysin.nextLine();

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