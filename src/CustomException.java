public class CustomException {

    public static class InvalidPersonTypeException extends Exception {
        public InvalidPersonTypeException(String type) {
            super("Invalid person type: " + type);
        }
    }

    public static class StudentNotFoundException extends Exception {
        public StudentNotFoundException(String id) {
            super("Student with ID " + id + " not found.");
        }
    }

    public static class AcademicMemberNotFoundException extends Exception {
        public AcademicMemberNotFoundException(String id) {
            super("Academic member with ID " + id + " not found.");
        }
    }

    public static class DepartmentNotFoundException extends Exception {
        public DepartmentNotFoundException(String department) {
            super("Department " + department + " not found.");
        }
    }

    public static class ProgramNotFoundException extends Exception {
        public ProgramNotFoundException(String code) {
            super("Program with code " + code + " not found.");
        }
    }

    public static class CourseNotFoundException extends Exception {
        public CourseNotFoundException(String code) {
            super("Course with code " + code + " not found.");
        }
    }

    public static class InvalidLetterGradeException extends Exception {
        public InvalidLetterGradeException(String grade) {
            super("Invalid letter grade: " + grade);
        }
    }
}
