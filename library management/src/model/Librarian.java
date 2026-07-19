package model;

/**
 * Librarian class represents a librarian in the library management system.
 * This class demonstrates inheritance by extending the Member class.
 * This class demonstrates method overriding by overriding the displayMember() method.
 */
public class Librarian extends Member {
    // Additional private field specific to Librarian
    private String employeeId;

    /**
     * Default constructor
     */
    public Librarian() {
        super();
    }

    /**
     * Parameterized constructor
     * @param memberId Unique identifier for the librarian
     * @param memberName Name of the librarian
     * @param phone Phone number of the librarian
     * @param email Email address of the librarian
     * @param employeeId Employee ID of the librarian
     */
    public Librarian(String memberId, String memberName, String phone, String email, String employeeId) {
        super(memberId, memberName, phone, email);
        this.employeeId = employeeId;
    }

    /**
     * Constructor with only employee-specific fields
     * @param employeeId Employee ID of the librarian
     */
    public Librarian(String employeeId) {
        this.employeeId = employeeId;
    }

    // Getter for employeeId
    public String getEmployeeId() {
        return employeeId;
    }

    // Setter for employeeId
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Overridden method to display librarian details in a formatted table
     * This demonstrates method overriding (polymorphism)
     * Includes additional employeeId field
     */
    @Override
    public void displayMember() {
        System.out.printf("%-15s %-25s %-15s %-30s %-15s%n",
                getMemberId(), getMemberName(), getPhone(), getEmail(), employeeId);
    }

    /**
     * Method to convert librarian to string format for file storage
     * @return String representation of librarian for file storage
     */
    @Override
    public String toString() {
        return getMemberId() + "," + getMemberName() + "," + getPhone() + "," + 
               getEmail() + "," + employeeId + ",LIBRARIAN";
    }

    /**
     * Method to create Librarian object from string (for file loading)
     * @param line String line from file
     * @return Librarian object
     */
    public static Librarian fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 6 && parts[5].equals("LIBRARIAN")) {
            return new Librarian(parts[0], parts[1], parts[2], parts[3], parts[4]);
        }
        return null;
    }
}
