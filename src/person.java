import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Base class representing a person in the system
public class person {
    String personClass;     // Type of person (e.g., student, faculty)
    String ID;              // Unique identifier
    String name;            // Person's full name
    String email;            // Email address
    String department;      // Department affiliation

    // Constructor to initialize all person fields
    public person(String personClass, String ID, String name, String email, String department) {
        this.personClass = personClass;
        this.ID = ID;
        this.name = name;
        this.email = email;
        this.department = department;
    }

// *********************** setter and getters ****************************

    public String getPersonClass() {
        return personClass;
    }
    public void setPersonClass(String personClass) {
        this.personClass = personClass;
    }
    public String getID() {
        return ID;
    }
    public void setID(String ID) {
        this.ID = ID;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

}

// Represents an academic member, subclass of person
class academicMembers extends person {
    // Pass parameters to the base class constructor
    public academicMembers(String personClass, String ID, String name, String email, String department) {
        super(personClass, ID, name, email, department);
    }
}

// Represents a student, subclass of person and implements Grade interface
class students extends person implements Grade {

    // Map to hold courses and corresponding letter grades for this student
    private Map<courses , String> personAndGradesMap;
    // List of courses the student is enrolled in
    private List<courses> coursList;

    // Constructor initializes course list and grade map
    public students(String personClass, String ID, String name, String email, String department) {
        super(personClass, ID, name, email, department);
        this.coursList = new ArrayList<>();
        this.personAndGradesMap = new HashMap<>();
    }

    // Calculates the GPA based on the grades and credits of enrolled courses
    public void calculateAverageGrade(PrintWriter writer) {
        double totalPoints = 0;
        int totalCredits = 0;

        // If no grades exist, print GPA as 0.00 and return
        if (personAndGradesMap == null || personAndGradesMap.isEmpty()) {
            writer.println("GPA: 0.00");
            return;
        }

        // Iterate over all courses and their letter grades
        for (Map.Entry<courses, String> entry : personAndGradesMap.entrySet()) {
            courses course = entry.getKey();
            String letterGrade = entry.getValue();

            // Get numeric grade point for the letter grade
            Double gradePoint = studentManagementSystem.getLetterGradeToPoint().get(letterGrade);

            // Calculate average GPA and print formatted result
            if (gradePoint != null) {
                int credit = Integer.parseInt(course.getCoursesCredit());

                totalPoints += gradePoint * credit;
                totalCredits += credit;
            }
        }

        double average = totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
        writer.println("GPA: " + String.format("%.2f", average));
    }



// *********************** setter and getters ****************************

    public List<courses> getCoursList() {
        return coursList;
    }
    public void setCoursList(List<courses> coursList) {
        this.coursList = coursList;
    }

    public Map<courses, String> getPersonAndGradesMap() {
        return personAndGradesMap;
    }
    public void setPersonAndGradesMap(Map<courses, String> personAndGradesMap) {
        this.personAndGradesMap = personAndGradesMap;
    }
}