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
        this.name = name;
        this.fullName = fullName;
        this.confShort = confShort;
        this.conference = conference;
        this.coach = coach;
        this.seed = seed;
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

    @Override
    public String toString() {
        return fullName + " from the " + conference + " "
            + confShort + " Coach: " + coach + " [" + seed + "]";
    }
}