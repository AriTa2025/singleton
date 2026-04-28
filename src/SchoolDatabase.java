public class SchoolDatabase {
    private static SchoolDatabase instance = new SchoolDatabase();
    private int totalStudents;

    // private constructor (prevents new objects)
    private SchoolDatabase() {
        totalStudents = 0;
        System.out.println("Connected to central school database.");
    }

    // global access method
    public static SchoolDatabase getInstance() {
        return instance;
    }

    public void addStudent(int x) {
        totalStudents = totalStudents + x;
    }

    public void removeStudent(int x) {
        totalStudents = totalStudents - x;
    }

    public int getTotalStudents() {
        return totalStudents;
    }

    public void accessGrades() {
        System.out.println("Accessing student grades...");
    }

    public void accessTimetable() {
        System.out.println("Accessing timetable...");
    }

    public void accessAttendance() {
        System.out.println("Accessing attendance...");
    }
}