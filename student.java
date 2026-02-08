import java.io.*;
import java.util.*;


public class student {

    static class Student {
        private int id;
        private String name;
        private int age;
        private int score;

        public Student(int id, String name, int age, int score) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.score = score;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public int getAge() { return age; }
        public int getScore() { return score; }

        public void setScore(int score) {
            this.score = score;
        }

        public String toString() {
            return id + " " + name + " " + age + " " + score;
        }

        public String toFileFormat() {
            return id + "," + name + "," + age + "," + score;
        }
    }

    private static final String FILE_NAME = "students.txt";
    private static List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        loadFromFile();
        displayStudents();
        processData();
        userMenu();
        saveToFile();
    }

    private static void loadFromFile() {
        File file = new File("students");

        if (!file.exists()) {
            System.out.println("File not found. Starting with empty list.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length != 4) {
                    System.out.println("Invalid data format: " + line);
                    continue;
                }

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    int age = Integer.parseInt(parts[2].trim());
                    int score = Integer.parseInt(parts[3].trim());

                    students.add(new Student(id, name, age, score));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format: " + line);
                }
            }

            if (students.isEmpty()) {
                System.out.println("File is empty.");
            } else {
                System.out.println("Loaded " + students.size() + " students from the file.");
            }

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    private static void displayStudents() {
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void processData() {
        if (students.isEmpty()) return;

        int total = 0;
        Student top = students.get(0);
        Student lowest = students.get(0);

        for (Student s : students) {
            total += s.getScore();

            if (s.getScore() > top.getScore()) {
                top = s;
            }
            if (s.getScore() < lowest.getScore()) {
                lowest = s;
            }
        }

        double average = (double) total / students.size();

        System.out.println("\nAverage score: " + average);
        System.out.println("Top student: " + top.getName() + " (" + top.getScore() + ")");
        System.out.println("Lowest student: " + lowest.getName() + " (" + lowest.getScore() + ")");

        System.out.println("\nStudents who passed:");
        boolean passedFound = false;
        for (Student s : students) {
            if (s.getScore() >= 60) {
                System.out.println(s);
                passedFound = true;
            }
        }
        if (!passedFound) System.out.println("None");

        System.out.println("\nStudents who failed:");
        boolean failedFound = false;
        for (Student s : students) {
            if (s.getScore() < 60) {
                System.out.println(s);
                failedFound = true;
            }
        }
        if (!failedFound) System.out.println("None");
    }

    private static void userMenu() {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Update Student Score");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            try {
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        addStudent(sc);
                        break;
                    case 2:
                        updateScore(sc);
                        break;
                    case 3:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input.");
                sc.nextLine();
            }
        }
    }

    private static void addStudent(Scanner sc) {
        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            System.out.print("Enter Score: ");
            int score = sc.nextInt();

            students.add(new Student(id, name, age, score));
            System.out.println("Student added successfully.");

        } catch (InputMismatchException e) {
            System.out.println("Invalid input.");
            sc.nextLine();
        }
    }

    private static void updateScore(Scanner sc) {
        try {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            for (Student s : students) {
                if (s.getId() == id) {
                    System.out.print("Enter new score: ");
                    int newScore = sc.nextInt();
                    s.setScore(newScore);
                    System.out.println("Score updated.");
                    return;
                }
            }
            System.out.println("Student not found.");

        } catch (InputMismatchException e) {
            System.out.println("Invalid input.");
            sc.nextLine();
        }
    }

    private static void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                bw.write(s.toFileFormat());
                bw.newLine();
            }
            System.out.println("\nData saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }
}