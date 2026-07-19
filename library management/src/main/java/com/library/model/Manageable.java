package com.library.model;

/**
 * Manageable interface defines the contract for entities that can be managed.
 * This interface demonstrates abstraction and polymorphism in Java.
 * Classes implementing this interface must provide implementations for CRUD operations.
 * 
 * @param <T> The type of entity being managed
 */
public interface Manageable<T> {
    
    /**
     * Adds a new entity to the management system.
     * @param entity The entity to add
     * @return true if addition was successful, false otherwise
     */
    boolean add(T entity);
    
    /**
     * Removes an entity from the management system.
     * @param entity The entity to remove
     * @return true if removal was successful, false otherwise
     */
    boolean remove(T entity);
    
    /**
     * Updates an existing entity in the management system.
     * @param entity The entity with updated information
     * @return true if update was successful, false otherwise
     */
    boolean update(T entity);
    
    /**
     * Searches for an entity in the management system.
     * @param searchTerm The search term to look for
     * @return The found entity, or null if not found
     */
    T search(String searchTerm);
}
