public class Main {
    public static void main(String[] args) {


        SchoolDatabase gradesSystem = SchoolDatabase.getInstance();
        gradesSystem.accessGrades();
        gradesSystem.addStudent(5);


        SchoolDatabase timetableSystem = SchoolDatabase.getInstance();
        timetableSystem.accessTimetable();
        timetableSystem.removeStudent(2);


        SchoolDatabase attendanceSystem = SchoolDatabase.getInstance();
        attendanceSystem.accessAttendance();


        System.out.println("Total students: " + attendanceSystem.getTotalStudents());
    }
}