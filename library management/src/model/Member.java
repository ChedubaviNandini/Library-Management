package model;

/**
 * Member class represents a member in the library management system.
 * This class demonstrates encapsulation by making fields private and providing public getters and setters.
 * This class will be inherited by Librarian class to demonstrate inheritance.
 */
public class Member {
    // Private fields for encapsulation
    private String memberId;
    private String memberName;
    private String phone;
    private String email;

    /**
     * Default constructor
     */
    public Member() {
    }

    /**
     * Parameterized constructor
     * @param memberId Unique identifier for the member
     * @param memberName Name of the member
     * @param phone Phone number of the member
     * @param email Email address of the member
     */
    public Member(String memberId, String memberName, String phone, String email) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.phone = phone;
        this.email = email;
    }

    // Getter for memberId
    public String getMemberId() {
        return memberId;
    }

    // Setter for memberId
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    // Getter for memberName
    public String getMemberName() {
        return memberName;
    }

    // Setter for memberName
    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    // Getter for phone
    public String getPhone() {
        return phone;
    }

    // Setter for phone
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Getter for email
    public String getEmail() {
        return email;
    }

    // Setter for email
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Method to display member details in a formatted table
     * This method can be overridden in child classes (polymorphism)
     */
    public void displayMember() {
        System.out.printf("%-15s %-25s %-15s %-30s%n",
                memberId, memberName, phone, email);
    }

    /**
     * Method to convert member to string format for file storage
     * @return String representation of member for file storage
     */
    @Override
    public String toString() {
        return memberId + "," + memberName + "," + phone + "," + email;
    }

    /**
     * Method to create Member object from string (for file loading)
     * @param line String line from file
     * @return Member object
     */
    public static Member fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 4) {
            return new Member(parts[0], parts[1], parts[2], parts[3]);
        }
        return null;
    }
}
