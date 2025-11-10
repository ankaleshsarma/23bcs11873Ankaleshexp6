import java.io.*;
import java.util.Scanner;

/**
 * Student class that implements Serializable interface
 * to enable object persistence through serialization
 */
class Student implements Serializable {
    // serialVersionUID for version control during serialization
    private static final long serialVersionUID = 1L;
    
    // Student attributes
    private int studentID;
    private String name;
    private double grade;
    
    // Constructor
    public Student(int studentID, String name, double grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }
    
    // Getters
    public int getStudentID() {
        return studentID;
    }
    
    public String getName() {
        return name;
    }
    
    public double getGrade() {
        return grade;
    }
    
    // Setters
    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setGrade(double grade) {
        this.grade = grade;
    }
    
    // toString method for easy display
    @Override
    public String toString() {
        return "Student Details:\n" +
               "  Student ID: " + studentID + "\n" +
               "  Name: " + name + "\n" +
               "  Grade: " + grade;
    }
}

/**
 * Main class demonstrating serialization and deserialization
 */
public class StudentSerializationDemo {
    
    // File name to store serialized object
    private static final String FILE_NAME = "student.ser";
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Student Serialization Demo ===\n");
        
        // Menu-driven program
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Create and Serialize Student");
            System.out.println("2. Deserialize and Display Student");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    createAndSerializeStudent(scanner);
                    break;
                case "2":
                    deserializeAndDisplayStudent();
                    break;
                case "3":
                    System.out.println("\nExiting program. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    /**
     * Method to create a Student object and serialize it to a file
     */
    private static void createAndSerializeStudent(Scanner scanner) {
        System.out.println("\n--- Create Student ---");
        
        try {
            // Get student information from user
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter Student Grade: ");
            double grade = Double.parseDouble(scanner.nextLine());
            
            // Create Student object
            Student student = new Student(id, name, grade);
            
            // Serialize the student object
            serializeStudent(student);
            
            System.out.println("\n✓ Student created and serialized successfully!");
            System.out.println("\n" + student);
            
        } catch (NumberFormatException e) {
            System.out.println("\n✗ Invalid input format. Please enter valid numbers.");
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }
    
    /**
     * Serializes a Student object to a file
     */
    private static void serializeStudent(Student student) {
        FileOutputStream fileOut = null;
        ObjectOutputStream objectOut = null;
        
        try {
            // Create FileOutputStream to write to file
            fileOut = new FileOutputStream(FILE_NAME);
            
            // Create ObjectOutputStream to write objects
            objectOut = new ObjectOutputStream(fileOut);
            
            // Write (serialize) the student object
            objectOut.writeObject(student);
            
            System.out.println("\n[Serialization Process]");
            System.out.println("→ Student object converted to byte stream");
            System.out.println("→ Saved to file: " + FILE_NAME);
            
        } catch (IOException e) {
            System.out.println("\n✗ Serialization failed: " + e.getMessage());
        } finally {
            // Close streams
            try {
                if (objectOut != null) objectOut.close();
                if (fileOut != null) fileOut.close();
            } catch (IOException e) {
                System.out.println("Error closing streams: " + e.getMessage());
            }
        }
    }
    
    /**
     * Deserializes a Student object from file and displays it
     */
    private static void deserializeAndDisplayStudent() {
        System.out.println("\n--- Deserialize Student ---");
        
        FileInputStream fileIn = null;
        ObjectInputStream objectIn = null;
        
        try {
            // Create FileInputStream to read from file
            fileIn = new FileInputStream(FILE_NAME);
            
            // Create ObjectInputStream to read objects
            objectIn = new ObjectInputStream(fileIn);
            
            System.out.println("\n[Deserialization Process]");
            System.out.println("→ Reading from file: " + FILE_NAME);
            
            // Read (deserialize) the student object
            Student student = (Student) objectIn.readObject();
            
            System.out.println("→ Byte stream converted back to Student object");
            System.out.println("\n✓ Student deserialized successfully!");
            
            // Display the retrieved student data
            System.out.println("\n" + student);
            
        } catch (FileNotFoundException e) {
            System.out.println("\n✗ File not found: " + FILE_NAME);
            System.out.println("Please create and serialize a student first (Option 1).");
        } catch (IOException e) {
            System.out.println("\n✗ Deserialization failed: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("\n✗ Student class not found: " + e.getMessage());
        } finally {
            // Close streams
            try {
                if (objectIn != null) objectIn.close();
                if (fileIn != null) fileIn.close();
            } catch (IOException e) {
                System.out.println("Error closing streams: " + e.getMessage());
            }
        }
    }
}

/**
 * KEY CONCEPTS EXPLAINED:
 * 
 * 1. SERIALIZABLE INTERFACE:
 *    - Marker interface (no methods to implement)
 *    - Indicates that the class can be serialized
 *    - Required for ObjectOutputStream to work
 * 
 * 2. serialVersionUID:
 *    - Unique identifier for each Serializable class
 *    - Ensures the sender and receiver are compatible
 *    - Prevents InvalidClassException during deserialization
 * 
 * 3. SERIALIZATION PROCESS:
 *    - Converts object state into byte stream
 *    - Uses ObjectOutputStream.writeObject()
 *    - Saves to file using FileOutputStream
 *    - All non-transient fields are saved
 * 
 * 4. DESERIALIZATION PROCESS:
 *    - Reconstructs object from byte stream
 *    - Uses ObjectInputStream.readObject()
 *    - Reads from file using FileInputStream
 *    - Returns Object (needs casting to Student)
 * 
 * 5. EXCEPTIONS TO HANDLE:
 *    - IOException: File I/O errors
 *    - FileNotFoundException: File doesn't exist
 *    - ClassNotFoundException: Class definition not found
 *    - InvalidClassException: serialVersionUID mismatch
 * 
 * 6. TRANSIENT KEYWORD:
 *    - Fields marked 'transient' are NOT serialized
 *    - Example: private transient String password;
 *    - Used for sensitive data or derived values
