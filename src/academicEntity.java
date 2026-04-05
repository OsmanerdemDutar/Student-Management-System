import java.io.PrintWriter;
import java.util.*;

public class academicEntity {
    String code;
    String name;
    String description;

    public academicEntity(String code, String name, String description) {
        this.code = code;
        this.name = name;
        this.description = description;
    }

// *********************** setter and getters ****************************


    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}

class departments extends academicEntity{
    person headOfDepartment;

    public departments(String code, String name, String description , person headOfDepartment) {
        super(code, name, description);
        this.headOfDepartment = headOfDepartment;
    }



// *********************** setter and getters ****************************

    public person getHeadOfDepartment() {
        return headOfDepartment;
    }
    public void setHeadOfDepartment(person headOfDepartment) {
        this.headOfDepartment = headOfDepartment;
    }
}

class programs extends academicEntity {

    String department;
    String degreeLevel;
    String totalCredits;
    private List<courses> coursesOfProgramList = new ArrayList<>();

    public programs(String code, String name, String description,String department, String degreeLevel, String totalCredits) {
        super(code,name,description);
        this.department = department;
        this.degreeLevel = degreeLevel;
        this.totalCredits = totalCredits;
    }



// *********************** setter and getters ****************************

    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getDegreeLevel() {
        return degreeLevel;
    }
    public void setDegreeLevel(String degreeLevel) {
        this.degreeLevel = degreeLevel;
    }
    public String getTotalCredits() {
        return totalCredits;
    }
    public void setTotalCredits(String totalCredits) {
        this.totalCredits = totalCredits;
    }

    public List<courses> getCoursesOfProgramList() {
        return coursesOfProgramList;
    }
}

class courses extends academicEntity implements Grade{
    String coursesCredit;
    String semester;
    String courseCode;
    private List<students> enrolledStudents = new ArrayList<>();

    person instructor;

    // Grades recognized by the system, used for distribution tracking
    List<String> gradeList = Arrays.asList("A1", "A2", "B1", "B2", "C1", "C2", "D", "F");
    private Map<String, Integer> gradeDistribution = new LinkedHashMap<>();



    public courses(String code, String name, String description, String coursesCredit, String semester, String courseCode) {
        super(code, name, description);
        this.coursesCredit = coursesCredit;
        this.semester = semester;
        this.courseCode = courseCode;

        // Initialize gradeDistribution map with zero counts for all valid grades
        for (String grade : gradeList){
            gradeDistribution.put(grade, 0);
        }
    }

    // Prints only grades with counts > 0 to avoid clutter
    public void printGradeDistribution(PrintWriter writer) {

        for (Map.Entry<String, Integer> entry : gradeDistribution.entrySet()) {
            if (entry.getValue() > 0) {
                writer.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }

    /*
     * Calculates the average grade point for the course based on the grade distribution.
     * The average is weighted by the number of students who received each grade.
     * Points are retrieved from a central static map in studentManagementSystem.
     * Defensive check included for nulls if a grade is not found in the map.
     */
    public void calculateAverageGrade(PrintWriter writer) {
        double totalPoints = 0;
        int totalStudents = 0;

        for (Map.Entry<String, Integer> entry : gradeDistribution.entrySet()) {
            String grade = entry.getKey();
            int count = entry.getValue();
            Double point = studentManagementSystem.getLetterGradeToPoint().get(grade); // null olasılığına dikkat!

            if (point != null) {
                totalPoints += point * count;
                totalStudents += count;
            }
        }

        if (totalStudents == 0)
            writer.println("Average Grade: 0.00");
        else
            writer.println("Average Grade: "+String.format("%.2f", totalPoints / totalStudents));
    }



// *********************** setter and getters ****************************

    public String getCoursesCredit() {
        return coursesCredit;
    }
    public void setCoursesCredit(String coursesCredit) {
        this.coursesCredit = coursesCredit;
    }
    public String getSemester() {
        return semester;
    }
    public void setSemester(String semester) {
        this.semester = semester;
    }
    public String getCourseCode() {
        return courseCode;
    }
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void enrollStudent(students student) {
        enrolledStudents.add(student); // sıra korunur, tekrar olabilir
    }

    // Enroll student into the course; duplicates allowed if needed by design
    public List<students> getEnrolledStudents() {
        return enrolledStudents;
    }

    public person getInstructor() {
        return instructor;
    }
    public void setInstructor(person instructor) {
        this.instructor = instructor;
    }

    // Resets the grade count for a given grade to zero (could be used when updating grades)
    public void assignGrade(String grade) {
        gradeDistribution.put(grade, 0 );
    }
    public Map<String, Integer> getGradeDistribution() {
        return gradeDistribution;
    }
}
