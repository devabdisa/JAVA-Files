package labExam;

import java.io.*;

public class StudentRecord {
    private static final String FILE_NAME = "students.dat";
    private static final int RECORD_SIZE = 4 + 20 + 4; // ID (int) + Name (20 chars) + GPA (float)

    public static void main(String[] args) throws IOException {
        // Sample usage
        addStudent(1, "Alice", 3.5f);
        addStudent(2, "Bob", 3.8f);
        addStudent(3, "Charlie", 2.9f);

        System.out.println("\n--- All Students ---");
        readAllStudents();

        System.out.println("\n--- Search for ID 2 ---");
        searchStudentById(2);

        System.out.println("\n--- Update GPA for ID 1 ---");
        updateGPA(1, 4.0f);
        readAllStudents();

        System.out.println("\n--- Delete student ID 2 ---");
        deleteStudent(2);
        readAllStudents();
    }

    public static void addStudent(int id, String name, float gpa) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "rw")) {
            raf.seek(raf.length()); // move to end
            raf.writeInt(id);
            writeFixedString(raf, name, 20);
            raf.writeFloat(gpa);
            System.out.println("Added: " + id + " - " + name + " - " + gpa);
        }
    }

    public static void readAllStudents() throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "r")) {
            raf.seek(0);
            while (raf.getFilePointer() < raf.length()) {
                int id = raf.readInt();
                String name = readFixedString(raf, 20);
                float gpa = raf.readFloat();
                if (id != -1) {
                    System.out.println("ID: " + id + ", Name: " + name.trim() + ", GPA: " + gpa);
                }
            }
        }
    }

    public static void searchStudentById(int targetId) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "r")) {
            raf.seek(0);
            while (raf.getFilePointer() < raf.length()) {
                long position = raf.getFilePointer();
                int id = raf.readInt();
                String name = readFixedString(raf, 20);
                float gpa = raf.readFloat();
                if (id == targetId) {
                    System.out.println("Found: ID=" + id + ", Name=" + name.trim() + ", GPA=" + gpa);
                    return;
                }
            }
            System.out.println("Student not found.");
        }
    }

    public static void updateGPA(int targetId, float newGPA) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "rw")) {
            raf.seek(0);
            while (raf.getFilePointer() < raf.length()) {
                long position = raf.getFilePointer();
                int id = raf.readInt();
                if (id == targetId) {
                    raf.skipBytes(20); // skip name
                    raf.writeFloat(newGPA);
                    System.out.println("GPA updated for ID " + targetId);
                    return;
                } else {
                    raf.skipBytes(20 + 4); // skip rest of the record
                }
            }
            System.out.println("Student ID not found for update.");
        }
    }

    public static void deleteStudent(int targetId) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "rw")) {
            raf.seek(0);
            while (raf.getFilePointer() < raf.length()) {
                long position = raf.getFilePointer();
                int id = raf.readInt();
                if (id == targetId) {
                    raf.seek(position); // go back
                    raf.writeInt(-1); // mark as deleted
                    System.out.println("Deleted student ID " + targetId);
                    return;
                } else {
                    raf.skipBytes(20 + 4); // skip rest of the record
                }
            }
            System.out.println("Student ID not found for deletion.");
        }
    }

    private static void writeFixedString(RandomAccessFile raf, String str, int length) throws IOException {
        StringBuilder sb = new StringBuilder(str);
        sb.setLength(length); // pad or cut
        raf.writeChars(sb.toString());
    }

    private static String readFixedString(RandomAccessFile raf, int length) throws IOException {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(raf.readChar());
        }
        return sb.toString();
    }
}

