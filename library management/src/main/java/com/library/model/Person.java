package com.library.model;

/**
 * Person is an abstract class representing a person in the library system.
 * This class demonstrates abstraction by defining common properties and behaviors
 * for all persons while leaving the displayDetails() method abstract for subclasses to implement.
 * This class also demonstrates encapsulation with private fields and public getters/setters.
 */
public abstract class Person {
    
    // Private fields for encapsulation
    private String id;
    private String name;
    private String phone;
    private String email;
    
    /**
     * Default constructor
     */
    public Person() {
    }
    
    /**
     * Parameterized constructor
     * @param id Unique identifier for the person
     * @param name Name of the person
     * @param phone Phone number of the person
     * @param email Email address of the person
     */
    public Person(String id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
    
    /**
     * Getter for id
     * @return The person's ID
     */
    public String getId() {
        return id;
    }
    
    /**
     * Setter for id
     * @param id The ID to set
     */
    public void setId(String id) {
        this.id = id;
    }
    
    /**
     * Getter for name
     * @return The person's name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Setter for name
     * @param name The name to set
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Getter for phone
     * @return The person's phone number
     */
    public String getPhone() {
        return phone;
    }
    
    /**
     * Setter for phone
     * @param phone The phone number to set
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    /**
     * Getter for email
     * @return The person's email address
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Setter for email
     * @param email The email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * Abstract method to display person details.
     * Subclasses must provide their own implementation.
     * This demonstrates abstraction and polymorphism.
     */
    public abstract void displayDetails();
    
    /**
     * Returns a string representation of the person.
     * Used for file storage.
     * @return String representation of the person
     */
    @Override
    public String toString() {
        return id + "," + name + "," + phone + "," + email;
    }
}
