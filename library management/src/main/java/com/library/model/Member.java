package com.library.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Member class represents a library member.
 * This class extends Person, demonstrating inheritance.
 * It overrides the displayDetails() method, demonstrating polymorphism.
 * It also demonstrates the use of ArrayList for managing issued books.
 */
public class Member extends Person {
    
    // Additional private fields specific to Member
    private String memberId;
    private String membershipType;
    private List<String> issuedBooks;
    
    // Static member to track total members
    private static int totalMembers = 0;
    
    /**
     * Default constructor
     */
    public Member() {
        super();
        this.issuedBooks = new ArrayList<>();
        this.membershipType = "Regular";
    }
    
    /**
     * Parameterized constructor
     * @param memberId Unique identifier for the member
     * @param name Name of the member
     * @param phone Phone number of the member
     * @param email Email address of the member
     * @param membershipType Type of membership (Regular, Premium, etc.)
     */
    public Member(String memberId, String name, String phone, String email, String membershipType) {
        super(memberId, name, phone, email);
        this.memberId = memberId;
        this.membershipType = membershipType;
        this.issuedBooks = new ArrayList<>();
        totalMembers++;
    }
    
    /**
     * Constructor with default membership type
     * Method overloading - same name, different parameters
     * @param memberId Unique identifier for the member
     * @param name Name of the member
     * @param phone Phone number of the member
     * @param email Email address of the member
     */
    public Member(String memberId, String name, String phone, String email) {
        this(memberId, name, phone, email, "Regular");
    }
    
    // Getter for memberId
    public String getMemberId() {
        return memberId;
    }
    
    // Setter for memberId
    public void setMemberId(String memberId) {
        this.memberId = memberId;
        setId(memberId);
    }
    
    // Getter for membershipType
    public String getMembershipType() {
        return membershipType;
    }
    
    // Setter for membershipType
    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }
    
    // Getter for issuedBooks
    public List<String> getIssuedBooks() {
        return issuedBooks;
    }
    
    // Setter for issuedBooks
    public void setIssuedBooks(List<String> issuedBooks) {
        this.issuedBooks = issuedBooks;
    }
    
    /**
     * Static method to get total members
     * @return Total number of members created
     */
    public static int getTotalMembers() {
        return totalMembers;
    }
    
    /**
     * Method to add an issued book to the member's list
     * @param bookId The ID of the book being issued
     */
    public void addIssuedBook(String bookId) {
        if (!issuedBooks.contains(bookId)) {
            issuedBooks.add(bookId);
        }
    }
    
    /**
     * Method to remove an issued book from the member's list
     * @param bookId The ID of the book being returned
     */
    public void removeIssuedBook(String bookId) {
        issuedBooks.remove(bookId);
    }
    
    /**
     * Method to get the count of books currently issued to this member
     * @return Number of issued books
     */
    public int getIssuedBooksCount() {
        return issuedBooks.size();
    }
    
    /**
     * Overridden method to display member details
     * This demonstrates method overriding (polymorphism)
     */
    @Override
    public void displayDetails() {
        System.out.printf("%-15s %-25s %-15s %-30s %-15s %-10d%n",
                memberId, getName(), getPhone(), getEmail(), membershipType, getIssuedBooksCount());
    }
    
    /**
     * Returns a string representation of the member for file storage
     * @return CSV format string of member data
     */
    @Override
    public String toString() {
        return memberId + "," + getName() + "," + getPhone() + "," + getEmail() + "," + 
               membershipType + "," + String.join(";", issuedBooks) + ",MEMBER";
    }
    
    /**
     * Creates a Member object from a string (for file loading)
     * @param line CSV format string from file
     * @return Member object or null if parsing fails
     */
    public static Member fromString(String line) {
        try {
            String[] parts = line.split(",");
            if (parts.length >= 6 && parts[parts.length - 1].equals("MEMBER")) {
                Member member = new Member(parts[0], parts[1], parts[2], parts[3], parts[4]);
                if (parts.length > 6 && !parts[5].isEmpty()) {
                    String[] books = parts[5].split(";");
                    for (String book : books) {
                        member.addIssuedBook(book);
                    }
                }
                return member;
            }
        } catch (Exception e) {
            System.err.println("Error parsing member data: " + e.getMessage());
        }
        return null;
    }
}
