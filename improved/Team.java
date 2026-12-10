package org.nit;

/**
 * This class contains the code for NIT Tournament Assignment.
 *
 * @version 1.0, 11/7/2025
 * @author Anna McFerrin
 */

public class Team {
    private String name;
    private String fullName;
    private String confShort;
    private String conference;
    private String coach;
    private String seed;

    public Team(String name, String fullName, String confShort,
                String conference, String coach, String seed) {
        this.name = validateField(name);
        this.fullName = validateField(fullName);
        this.confShort = validateField(confShort);
        this.conference = validateField(conference);
        this.coach = validateField(coach);
        this.seed = validateField(seed);
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getFullName() {
        return fullName;
    }

    public String getConfShort() {
        return confShort;
    }

    public String getConference() {
        return conference;
    }

    public String getCoach() {
        return coach;
    }

    public String getSeed() {
        return seed;
    }

    private static String validateField(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid team data.");
        }

        value = value.trim();

        if (value.length() > 200) {
            throw new IllegalArgumentException("Team field is too long.");
        }

        for (int i = 0; i < value.length(); i++) {
            if (Character.isISOControl(value.charAt(i))) {
                throw new IllegalArgumentException(
                    "Team field contains invalid characters.");
            }
        }

        return value;
    }

    @Override
    public String toString() {
        return fullName + " from the " + conference + " "
            + confShort + " Coach: " + coach + " [" + seed + "]";
    }
}