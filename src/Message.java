package project;

/**
 * Abstract class project.Message represents a message in the social network.
 * It can be either a user status update or an advertisement.
 *
 * Each message has content, an age limit, and a timestamp.
 *
 * Manal Sawli
 */
public abstract class Message implements Comparable {

    protected String content;   // Content of the message
    protected int ageLimit;     // Minimum age required to view the message
    protected int timestamp;    // Timestamp of the message (higher = newer)

    /**
     * Constructor for Message
     *
     * @param content message content
     * @param ageLimit minimum age to view the message
     * @param timestamp timestamp of the message
     */
    public Message(String content, int ageLimit, int timestamp) {
        this.content = content;
        this.ageLimit = ageLimit;
        this.timestamp = timestamp;
    }

    /**
     * Getter for timestamp
     *
     * @return timestamp of the message
     */
    public int getTimestamp() {
        return timestamp;
    }

    /**
     * Compare messages based on timestamp for sorting.
     * Newer messages are considered "smaller" for descending order.
     *
     * @param o another Message object
     * @return -1 if this is newer, 1 if older, 0 if same
     */
    @Override
    public int compareTo(Object o) {
        Message other = (Message) o;

        if (this.timestamp > other.timestamp) return -1;
        if (this.timestamp < other.timestamp) return 1;
        return 0;
    }

    /**
     * Abstract method to convert a message to a string.
     * Must be implemented by subclasses (e.g., StatusUpdate, Ad).
     *
     * @return string representation of the message
     */
    @Override
    public abstract String toString();
}
