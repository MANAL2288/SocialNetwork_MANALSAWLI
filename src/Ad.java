package project;

/**
 * project.Ad class represents an advertisement message.
 * Extends the project.Message class.
 *
 * Manal Sawli
 */
public class Ad extends Message {

    /** Name of the company posting the ad */
    private String companyName;

    /** Indicates whether the ad is paid or unpaid */
    private boolean paid;

    /**
     * Constructor for project.Ad
     *
     * @param content The content of the ad
     * @param companyName The name of the company
     * @param ageLimit Minimum age required to view the ad
     * @param paid True if the ad is paid, false if unpaid
     * @param timestamp Timestamp of the ad creation
     */
    public Ad(String content, String companyName, int ageLimit, boolean paid, int timestamp) {
        super(content, ageLimit, timestamp);
        this.companyName = companyName;
        this.paid = paid;
    }

    /**
     * Returns a string representation of the project.Ad
     *
     * @return A formatted string with ad details
     */
    @Override
    public String toString() {
        String paidStr = paid ? "paid" : "unpaid";
        return "project.Ad: " + timestamp + ", " + companyName + ", " + ageLimit + ", " + paidStr + ", " + content;
    }
}
