package com.library.repository;

import com.library.model.Member;
import com.library.model.Librarian;
import com.library.model.Person;
import com.library.util.FileManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * MemberRepository class handles data persistence for Member and Librarian objects.
 * This class demonstrates the Repository pattern for data access.
 * It provides methods to load and save members from/to file storage.
 */
public class MemberRepository {
    
    private static final String MEMBERS_FILE = "members.txt";
    
    /**
     * Loads all members from the file.
     * @return List of Person objects (Member and Librarian)
     */
    public List<Person> loadAllMembers() {
        List<Person> members = new ArrayList<>();
        try {
            List<String> lines = FileManager.readFile(MEMBERS_FILE);
            for (String line : lines) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    String type = parts[parts.length - 1];
                    if (type.equals("LIBRARIAN")) {
                        Librarian librarian = Librarian.fromString(line);
                        if (librarian != null) {
                            members.add(librarian);
                        }
                    } else if (type.equals("MEMBER")) {
                        Member member = Member.fromString(line);
                        if (member != null) {
                            members.add(member);
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading members: " + e.getMessage());
        }
        return members;
    }
    
    /**
     * Saves all members to the file.
     * @param members List of Person objects to save
     */
    public void saveAllMembers(List<Person> members) {
        List<String> lines = new ArrayList<>();
        for (Person person : members) {
            lines.add(person.toString());
        }
        try {
            FileManager.writeFile(MEMBERS_FILE, lines);
            System.out.println("Members saved successfully!");
        } catch (IOException e) {
            System.err.println("Error saving members: " + e.getMessage());
        }
    }
    
    /**
     * Adds a single member to the file.
     * @param person The Person object to add
     */
    public void addMember(Person person) {
        try {
            FileManager.appendToFile(MEMBERS_FILE, person.toString());
        } catch (IOException e) {
            System.err.println("Error adding member: " + e.getMessage());
        }
    }
    
    /**
     * Checks if a member ID exists in the repository.
     * @param memberId The member ID to check
     * @return true if exists, false otherwise
     */
    public boolean memberIdExists(String memberId) {
        List<Person> members = loadAllMembers();
        for (Person person : members) {
            if (person.getId().equalsIgnoreCase(memberId)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Finds a member by ID.
     * @param memberId The member ID to search for
     * @return The Person object if found, null otherwise
     */
    public Person findMemberById(String memberId) {
        List<Person> members = loadAllMembers();
        for (Person person : members) {
            if (person.getId().equalsIgnoreCase(memberId)) {
                return person;
            }
        }
        return null;
    }
    
    /**
     * Finds members by name.
     * @param name The name to search for
     * @return List of matching Person objects
     */
    public List<Person> findMembersByName(String name) {
        List<Person> members = loadAllMembers();
        List<Person> matchingMembers = new ArrayList<>();
        for (Person person : members) {
            if (person.getName().toLowerCase().contains(name.toLowerCase())) {
                matchingMembers.add(person);
            }
        }
        return matchingMembers;
    }
    
    /**
     * Gets only regular members (not librarians).
     * @return List of Member objects
     */
    public List<Member> getRegularMembers() {
        List<Person> allMembers = loadAllMembers();
        List<Member> regularMembers = new ArrayList<>();
        for (Person person : allMembers) {
            if (person instanceof Member) {
                regularMembers.add((Member) person);
            }
        }
        return regularMembers;
    }
    
    /**
     * Gets only librarians.
     * @return List of Librarian objects
     */
    public List<Librarian> getLibrarians() {
        List<Person> allMembers = loadAllMembers();
        List<Librarian> librarians = new ArrayList<>();
        for (Person person : allMembers) {
            if (person instanceof Librarian) {
                librarians.add((Librarian) person);
            }
        }
        return librarians;
    }
    
    /**
     * Gets the total count of members.
     * @return Total number of members
     */
    public int getTotalMemberCount() {
        return loadAllMembers().size();
    }
}
