package project;

/**
 * project.CorporateProfile class represents a company's profile.
 * It stores the company name and provides access to it.
 *
 * Manal Sawli
 */
public class CorporateProfile extends Profile {


    /**
     * Constructor for project.CorporateProfile
     *
     * @param name The name of the company
     */
    public CorporateProfile(String name) {
        super(name);
    }

    /**
     * Returns the name of the company
     *
     * @return name
     */
    public String getCompanyName() {
        return name;
    }

    /**
     * Returns a string representation of the corporate profile
     *
     * @return formatted string with company name
     */
    @Override
    public String toString() {
        return "Corporate Profile: " + name;
    }
}
