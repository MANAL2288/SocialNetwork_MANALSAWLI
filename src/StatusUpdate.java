package project;

/**
 * project.StatusUpdate class represents a user's status update on the social network.
 * Extends the abstract project.Message class.
 *
 * Manal Sawli
 */
public class StatusUpdate extends Message {

    /** Author (username) of the status update */
    private String author;

    /** Privacy level of the status update */
    private int privacy;

    /**
     * Constructor for project.StatusUpdate
     *
     * @param content The content of the status
     * @param author The author (username) of the status
     * @param privacy Privacy level
     * @param ageLimit Minimum age required to view the status
     * @param timestamp Timestamp of the status creation
     */
    public StatusUpdate(String content, String author, int privacy, int ageLimit, int timestamp) {
        super(content, ageLimit, timestamp);
        this.author = author;
        this.privacy = privacy;
    }
    public String getAuthor() {
        return author;
    }

    public int getPrivacy() {
        return privacy;
    }

    public int getAgeLimit() {
        return ageLimit;
    }

    public int getTimestamp() {
        return timestamp;
    }

    /**
     * Returns a string representation of the status update
     *
     * @return formatted string with timestamp, author, privacy, ageLimit, and content
     */
    @Override
    public String toString() {
        return "Status update: " + timestamp + ", " + author + ", " + privacy + ", " + ageLimit + ", " + content;
    }
}
