package com.library.model;

/**
 * Librarian class represents a librarian in the library management system.
 * This class extends Person, demonstrating inheritance.
 * It overrides the displayDetails() method, demonstrating polymorphism.
 * It adds additional fields specific to librarians.
 */
public class Librarian extends Person {
    
    // Additional private fields specific to Librarian
    private String employeeId;
    private String designation;
    
    // Static member to track total librarians
    private static int totalLibrarians = 0;
    
    /**
     * Default constructor
     */
    public Librarian() {
        super();
        this.designation = "Librarian";
    }
    
    /**
     * Parameterized constructor
     * @param employeeId Unique employee ID for the librarian
     * @param name Name of the librarian
     * @param phone Phone number of the librarian
     * @param email Email address of the librarian
     * @param designation Job designation of the librarian
     */
    public Librarian(String employeeId, String name, String phone, String email, String designation) {
        super(employeeId, name, phone, email);
        this.employeeId = employeeId;
        this.designation = designation;
        totalLibrarians++;
    }
    
    /**
     * Constructor with default designation
     * Method overloading - same name, different parameters
     * @param employeeId Unique employee ID for the librarian
     * @param name Name of the librarian
     * @param phone Phone number of the librarian
     * @param email Email address of the librarian
     */
    public Librarian(String employeeId, String name, String phone, String email) {
        this(employeeId, name, phone, email, "Librarian");
    }
    
    // Getter for employeeId
    public String getEmployeeId() {
        return employeeId;
    }
    
    // Setter for employeeId
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
        setId(employeeId);
    }
    
    // Getter for designation
    public String getDesignation() {
        return designation;
    }
    
    // Setter for designation
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    
    /**
     * Static method to get total librarians
     * @return Total number of librarians created
     */
    public static int getTotalLibrarians() {
        return totalLibrarians;
    }
    
    /**
     * Overridden method to display librarian details
     * This demonstrates method overriding (polymorphism)
     * Includes additional employeeId and designation fields
     */
    @Override
    public void displayDetails() {
        System.out.printf("%-15s %-25s %-15s %-30s %-15s %-20s%n",
                employeeId, getName(), getPhone(), getEmail(), designation, "Staff");
    }
    
    /**
     * Returns a string representation of the librarian for file storage
     * @return CSV format string of librarian data
     */
    @Override
    public String toString() {
        return employeeId + "," + getName() + "," + getPhone() + "," + getEmail() + "," + 
               designation + ",LIBRARIAN";
    }
    
    /**
     * Creates a Librarian object from a string (for file loading)
     * @param line CSV format string from file
     * @return Librarian object or null if parsing fails
     */
    public static Librarian fromString(String line) {
        try {
            String[] parts = line.split(",");
            if (parts.length >= 6 && parts[5].equals("LIBRARIAN")) {
                return new Librarian(parts[0], parts[1], parts[2], parts[3], parts[4]);
            }
        } catch (Exception e) {
            System.err.println("Error parsing librarian data: " + e.getMessage());
        }
        return null;
    }
}
