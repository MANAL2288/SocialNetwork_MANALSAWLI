package project;

/**
 * Abstract class project.Profile represents a profile in the social network.
 * It can be either a personal user profile or a corporate profile.
 *
 * Each profile has a name and a wall (collection of messages/status updates).
 *
 * Manal Sawli
 */
public abstract class Profile {

    protected String name;  // Name of the profile (username or company name)
    protected Tree wall;    // Wall of the profile, storing messages in a tree structure

    /**
     * Constructor for Profile
     *
     * @param name name of the profile
     */
    public Profile(String name) {
        this.name = name;
        this.wall = new Tree(); // Initialize an empty wall
    }

    /**
     * Getter for the wall
     *
     * @return the wall (Tree) of the profile
     */
    public Tree getWall() {
        return wall;
    }

    /**
     * Getter for the profile name
     *
     * @return name of the profile
     */
    public String getName() {
        return name;
    }

    /**
     * Abstract method to convert a profile to a string.
     * Must be implemented by subclasses (e.g., UserProfile, CorporateProfile).
     *
     * @return string representation of the profile
     */
    @Override
    public abstract String toString();
}
