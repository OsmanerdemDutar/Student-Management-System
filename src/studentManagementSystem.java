import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import java.util.stream.Collectors;

public class studentManagementSystem {

    // Static map to convert letter grades to grade points used in GPA calculation
    private static final Map<String, Double> letterGradeToPoint = new HashMap<>();

    static {
        // Initialize letterGradeToPoint mapping for all valid letter grades
        letterGradeToPoint.put("A1", 4.00);
        letterGradeToPoint.put("A2", 3.50);
        letterGradeToPoint.put("B1", 3.00);
        letterGradeToPoint.put("B2", 2.50);
        letterGradeToPoint.put("C1", 2.00);
        letterGradeToPoint.put("C2", 1.50);
        letterGradeToPoint.put("D1", 1.00);
        letterGradeToPoint.put("D2", 0.50);
        letterGradeToPoint.put("F3", 0.00);
    }

    /*
     Loads all required data files sequentially and processes them.
     Each section prints a status message. Exceptions for missing or invalid data
     are caught but mostly not propagated to keep the loading process continuous.
    */
    public void loadAllFiles(String[] args, listManagementSystem lsm, PrintWriter writer) throws IOException {

        String filePath0 = args[0];
        String filePath1 = args[1];
        String filePath2 = args[2];
        String filePath3 = args[3];
        String filePath4 = args[4];
        String filePath5 = args[5];

        // Read the contents of input files and store as lists of string arrays
        List<String[]> personsFile = fileReader.readTxt(filePath0);
        List<String[]> departmentsFile = fileReader.readTxt(filePath1);
        List<String[]> programsFile = fileReader.readTxt(filePath2);
        List<String[]> coursesFile = fileReader.readTxt(filePath3);
        List<String[]> assignmentsFile = fileReader.readTxt(filePath4);
        List<String[]> gradesFile = fileReader.readTxt(filePath5);

        // Reading Person Information
        writer.println("Reading Person Information ");
        try {
            lsm.loadPersonsFromFile(personsFile, writer);
        } catch (CustomException.InvalidPersonTypeException e) {
            // Ignored to allow process continuation
        }

        // Reading Departments
        writer.println("Reading Departments ");
        try {
            lsm.loadDepartmentsFromFile(departmentsFile, writer);
        } catch (CustomException.AcademicMemberNotFoundException e) {
            // Ignored to allow process continuation
        }

        // Reading Programs
        writer.println("Reading Programs ");
        try {
            lsm.loadProgramsFromFile(programsFile, writer);
        } catch (CustomException.ProgramNotFoundException e) {
            writer.println(e.getMessage());
        }

        // Reading Courses
        writer.println("Reading Courses ");
        try {
            lsm.loadCoursesFromFile(coursesFile, writer);
        } catch (CustomException.ProgramNotFoundException e) {
            // Ignored to allow process continuation
        }

        // Reading Course Assignments
        writer.println("Reading Course Assignments ");
        try {
            lsm.assignmentFromFile(assignmentsFile, writer);
        } catch (CustomException.StudentNotFoundException | CustomException.AcademicMemberNotFoundException | CustomException.CourseNotFoundException e) {
            // Ignored to allow process continuation
        }

        // Reading Grades
        writer.println("Reading Grades ");
        try {
            lsm.calculateCourseAverage(gradesFile, writer);
        } catch (CustomException.StudentNotFoundException | CustomException.CourseNotFoundException | CustomException.InvalidLetterGradeException e) {
            // Ignored to allow process continuation
        }
    }

    // Writes all academic members (faculty) information to the output
    public void writeAcademicMembers(listManagementSystem lsm1,PrintWriter writer){

        writer.println("----------------------------------------\n" +
                       "            Academic Members\n" +
                       "----------------------------------------");

        // Iterate through persons and print details for those whose class is "F" (faculty)
        for (person p : lsm1.getPersonList()) {
            if (p.getPersonClass().equals("F")){
                writer.println("Faculty ID: " + p.getID());
                writer.println("Name: " + p.getName());
                writer.println("Email: " + p.getEmail());
                writer.println("Department: " + p.getDepartment());
                writer.println();

            }
        }
        writer.println("----------------------------------------");
    }

    // Writes all student information to the output
    public void writeStudents(listManagementSystem lsm1,PrintWriter writer){

        writer.println("----------------------------------------\n" +
                       "                STUDENTS\n" +
                       "----------------------------------------");

        // Iterate through persons and print details for those whose class is "S" (student)
        for(person p : lsm1.getPersonList()){
            if (p.getPersonClass().equals("S")){
                writer.println("Student ID: " + p.getID());
                writer.println("Name: " + p.getName());
                writer.println("Email: " + p.getEmail());
                writer.println("Major: " + p.getDepartment());
                writer.println("Status: Active");
                writer.println();


            }
        }
        writer.println("----------------------------------------");

    }

    // Writes department information including department code, name, and head of department.
    // If the head is not assigned, prints "Not assigned".
    public void writeDepartments(listManagementSystem lsm1,PrintWriter writer){

        writer.println("---------------------------------------\n" +
                       "              DEPARTMENTS\n" +
                       "---------------------------------------");

        for (departments d : lsm1.getDepartmentsList()){
            writer.println("Department Code: " + d.getCode());
            writer.println("Name: " + d.getName());
            // Print head's name if assigned, otherwise "Not assigned"
            writer.println("Head: " + (d.getHeadOfDepartment() != null ? d.getHeadOfDepartment().getName() : "Not assigned"));
            writer.println();
        }
        writer.println("----------------------------------------");

    }

    // Writes all program details sorted by program code.
    // Lists program code, name, department, degree level, required credits, and courses offered.
    // If no courses are assigned, prints " Courses: -".
    public void writePrograms(listManagementSystem lsm1,PrintWriter writer){

        List<programs> programList = new ArrayList<>(lsm1.getProgramsList());

        // Sort programs alphabetically by their code
        programList.sort(Comparator.comparing(programs::getCode));


        writer.println("--------------------------------------\n" +
                       "                PROGRAMS\n" +
                       "---------------------------------------");

        for (programs p : programList){
            writer.println("Program Code: " + p.getCode());
            writer.println("Name: " + p.getName());
            writer.println("Department: " + p.getDepartment());
            writer.println("Degree Level: " + p.getDegreeLevel());
            writer.println("Required Credits: " + p.getTotalCredits());

            if (p.getCoursesOfProgramList().isEmpty()){
                writer.println("Courses: -");
            }
            else {
            writer.print("Courses: {");
                // Print all course codes comma-separated
                for (int i = 0; i < p.getCoursesOfProgramList().size(); i++) {
                writer.print(p.getCoursesOfProgramList().get(i).getCode());
                if (i != p.getCoursesOfProgramList().size() - 1) {
                    writer.print(",");
                }
            }

            writer.println("}");
            writer.println();
            }
        }
        writer.println("----------------------------------------");
    }

    // Writes a simple list of courses sorted by their code.
    // Each course's code, name, department description, credits, and semester are printed.
    public void writeCourses(listManagementSystem lsm1,PrintWriter writer){

        writer.println("---------------------------------------\n" +
                       "                COURSES\n" +
                       "---------------------------------------");

        List<courses> courseList = new ArrayList<>(lsm1.getCoursList());
        courseList.sort(Comparator.comparing(courses::getCode));// Sort by course code


        for (courses c : courseList){
            writer.println("Course Code: " + c.getCode());
            writer.println("Name: " + c.getName());
            writer.println("Department: " + c.getDescription());
            writer.println("Credits: " + c.getCoursesCredit());
            writer.println("Semester: " + c.getSemester());
            writer.println();
        }
        writer.println("----------------------------------------");
    }

    // Writes detailed reports for each course, including instructor, enrolled students, grade distribution, and average grade.
    // Courses are sorted by their code. Prints a separator line between courses.
    public void writeCourseReports(listManagementSystem lsm1,PrintWriter writer){

        writer.println("----------------------------------------\n" +
                       "             COURSE REPORTS\n" +
                       "----------------------------------------");

        List<courses> courseList = new ArrayList<>(lsm1.getCoursList());
        courseList.sort(Comparator.comparing(courses::getCode));


        for (int i = 0; i < courseList.size(); i++){
            courses c = courseList.get(i);

            writer.println("Course Code: " + c.getCode());
            writer.println("Name: " + c.getName());
            writer.println("Department: " + c.getDescription());
            writer.println("Credits: " + c.getCoursesCredit());
            writer.println("Semester: " + c.getSemester());
            writer.println();

            // Print instructor name if assigned, otherwise show 'Not assigned'
            if(c.getInstructor() == null){
                writer.println("Instructor: Not assigned");
            }
            else{
            writer.println("Instructor: " + c.getInstructor().getName());
            }

            writer.println();

            // List enrolled students sorted by their numeric ID
            writer.println("Enrolled Students:");
            c.getEnrolledStudents().sort(Comparator.comparingInt(s -> Integer.parseInt(s.getID())));
            for (students s : c.getEnrolledStudents()) {
                writer.println("- " + s.getName() + " (ID: " + s.getID() + ")");
            }
            writer.println();

            // Print grade distribution and calculate average grade for the course
            writer.println("Grade Distribution:");
            c.printGradeDistribution(writer);
            writer.println();
            c.calculateAverageGrade(writer);
            writer.println();

            if (i == courseList.size() - 1) {
                writer.println();
            }
            writer.println("----------------------------------------");
            writer.println();
        }
    }

    // Writes detailed reports for each student including personal info, enrolled courses, completed courses with grades, and GPA.
    // Filters out only students and sorts their completed courses by course code before printing.
    public void writeStudentReports(listManagementSystem lsm1,PrintWriter writer){

        writer.println("----------------------------------------\n" +
                       "            STUDENT REPORTS\n" +
                       "----------------------------------------");

        // Collect only persons with personClass "S" (students)
        List<person> studentsOnly = lsm1.getPersonList().stream()
                .filter(p -> p.getPersonClass().equals("S"))
                .collect(Collectors.toList());

        for (int i = 0 ; i < lsm1.getPersonList().size() ; i++){

            person s = lsm1.getPersonList().get(i);

            if (s.getPersonClass().equals("S")){
                writer.println("Student ID: " + s.getID());
                writer.println("Name: " + s.getName());
                writer.println("Email: " + s.getEmail());
                writer.println("Major: " + s.getDepartment());
                writer.println("Status: Active");
                writer.println();
                writer.println();

                // List courses the student is enrolled in but has not completed yet (no grade recorded)
                writer.println("Enrolled Courses:");

                for (courses c : ((students)s).getCoursList()) {

                    if (!(((students)s).getPersonAndGradesMap().containsKey(c))) {
                        writer.println("- " + c.getName() + " (" + c.getCode() + ")");
                    }
                }

                writer.println();

                // List completed courses with grades, sorted by course code for clarity
                writer.println("Completed Courses:");

                List<Map.Entry<courses, String>> sortedGrades = new ArrayList<>(((students) s).getPersonAndGradesMap().entrySet());

                sortedGrades.sort(Comparator.comparing(e -> e.getKey().getCode()));


                for (Map.Entry<courses, String> entry : sortedGrades) {

                    courses c = entry.getKey();
                    String grade = entry.getValue();
                    writer.println("- " + c.getName() + " (" + c.getCode() + "): " + grade);
                }

                writer.println();


                // Calculate and print the GPA for the student
                ((students) s).calculateAverageGrade(writer);

                if(i == studentsOnly.size()-1){
                    writer.println();
                }

                writer.println("----------------------------------------");

                if(!(i == studentsOnly.size()-1)){
                writer.println();}
                }
        }
    }

    // Calls all the write methods in order to produce the full output report.
    // This centralizes report generation to one method.
    public void methodsCaller(listManagementSystem lsm1,PrintWriter writer){
        this.writeAcademicMembers(lsm1, writer);
        writer.println();
        this.writeStudents(lsm1, writer);
        writer.println();
        this.writeDepartments(lsm1, writer);
        writer.println();
        this.writePrograms(lsm1, writer);
        writer.println();
        this.writeCourses(lsm1, writer);
        writer.println();
        this.writeCourseReports(lsm1, writer);
        this.writeStudentReports(lsm1, writer);
    }


    public static Map<String, Double> getLetterGradeToPoint() {
        return letterGradeToPoint;
    }
}
