package project;

/**
 * project.UserProfile represents a personal user profile in the social network.
 * It extends the abstract Profile class.
 *
 * Each user profile has a username (name), an age, and a wall of status updates.
 *
 * Manal Sawli
 */
public class UserProfile extends Profile {

    private int age; // Age of the user

    /**
     * Constructor for UserProfile
     *
     * @param name username of the user
     * @param age age of the user
     */
    public UserProfile(String name, int age) {
        super(name);
        this.age = age;
    }

    /**
     * Getter for the user's age
     *
     * @return age of the user
     */
    public int getAge() {
        return age;
    }

    /**
     * Getter for the username
     *
     * @return username of the user
     */
    public String getUsername() {
        return name;
    }

    /**
     * Add a status update to the user's wall
     *
     * @param s status update to add
     */
    public void addStatus(StatusUpdate s) {
        wall.insert(s);
    }

    /**
     * Convert the user profile to a string
     *
     * @return formatted string: "User Profile: name, age"
     */
    @Override
    public String toString() {
        return "User Profile: " + name + ", " + age;
    }
}
