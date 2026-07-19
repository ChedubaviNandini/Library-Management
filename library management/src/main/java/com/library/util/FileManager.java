package com.library.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * FileManager class handles file operations for reading and writing data.
 * This class demonstrates file handling using BufferedReader, PrintWriter, FileReader, and FileWriter.
 * It provides methods to load and save data to files with proper exception handling.
 */
public class FileManager {
    
    /**
     * Reads all lines from a file and returns them as a list of strings.
     * @param filename The name of the file to read
     * @return List of strings containing the file contents
     * @throws IOException If file cannot be read
     */
    public static List<String> readFile(String filename) throws IOException {
        List<String> lines = new ArrayList<>();
        File file = new File(filename);
        
        if (!file.exists()) {
            return lines;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        
        return lines;
    }
    
    /**
     * Writes a list of strings to a file.
     * @param filename The name of the file to write
     * @param lines The list of strings to write
     * @throws IOException If file cannot be written
     */
    public static void writeFile(String filename, List<String> lines) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (String line : lines) {
                writer.println(line);
            }
        }
    }
    
    /**
     * Appends a single line to a file.
     * @param filename The name of the file to append to
     * @param line The line to append
     * @throws IOException If file cannot be written
     */
    public static void appendToFile(String filename, String line) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename, true))) {
            writer.println(line);
        }
    }
    
    /**
     * Checks if a file exists.
     * @param filename The name of the file to check
     * @return true if file exists, false otherwise
     */
    public static boolean fileExists(String filename) {
        return new File(filename).exists();
    }
    
    /**
     * Creates a new file if it doesn't exist.
     * @param filename The name of the file to create
     * @return true if file was created or already exists, false otherwise
     * @throws IOException If file cannot be created
     */
    public static boolean createFileIfNotExists(String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) {
            return file.createNewFile();
        }
        return true;
    }
    
    /**
     * Deletes a file if it exists.
     * @param filename The name of the file to delete
     * @return true if file was deleted, false otherwise
     */
    public static boolean deleteFile(String filename) {
        File file = new File(filename);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }
    
    /**
     * Gets the file size in bytes.
     * @param filename The name of the file
     * @return File size in bytes, or -1 if file doesn't exist
     */
    public static long getFileSize(String filename) {
        File file = new File(filename);
        if (file.exists()) {
            return file.length();
        }
        return -1;
    }
}
