import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class listManagementSystem {
    private List<courses> coursList;
    private List<programs> programsList;
    private List<person> personList;
    private List<departments> departmentsList;

    private Map<String,person> personMap;

    private Map<String , courses> coursesMap;

    public listManagementSystem() {
        this.coursList = new ArrayList<>();
        this.programsList = new ArrayList<>();
        this.personList = new ArrayList<>();
        this.departmentsList = new ArrayList<>();
        this.personMap = new HashMap<>();
        this.coursesMap = new HashMap<>();
    }

    /*
     * Loads program data from file lines and stores in programsList.
     */
    public void loadProgramsFromFile(List<String[]> ProgramLines , PrintWriter writer) throws CustomException.ProgramNotFoundException{

        for(String[] program : ProgramLines){
            String code = program[0];
            String name = program[1];
            String description = program[2];
            String department = program[3];
            String degreeLevel = program[4];
            String totalCredits = program[5];

            programs program1 = new programs(code, name, description, department, degreeLevel, totalCredits);
            programsList.add(program1);

        }

    }

    /*
     * Loads courses from file, links them to programs, updates coursesMap.
     * Throws ProgramNotFoundException if program code not found.
     */
    public void loadCoursesFromFile(List<String[]> coursesLine, PrintWriter writer) throws CustomException.ProgramNotFoundException{

        for (String[] course : coursesLine) {
            String code = course[0];
            String name = course[1];
            String description = course[2];
            String coursesCredit = course[3];
            String semester = course[4];
            String courseCode = course[5];


            courses course1 = new courses(code, name, description, coursesCredit, semester, courseCode);

            for (programs program : programsList) {
                if (program.getCode().equals(courseCode)) {
                    coursList.add(course1);
                    break;
                }
            }

            // Check if program exists for courseCode, add to coursList if yes
            boolean programFound2 = false;
            for (programs program : programsList){
                if (program.getCode().equals(courseCode)){
                    program.getCoursesOfProgramList().add(course1);
                    programFound2 = true;
                    break;
                }
            }

            if (!programFound2) {
                writer.println("Program " + courseCode + " Not Found");
                throw new CustomException.ProgramNotFoundException("Program " + courseCode + " Not Found");
            }
        }


        // Update map for quick course lookup
        for (courses c : coursList){
            this.coursesMap.put(c.getCode(), c);
        }
    }

    /*
     * Loads person records from file lines into personList and personMap.
     * Differentiates between students and academic members.
     * Throws InvalidPersonTypeException on unknown type.
     */
    public void loadPersonsFromFile(List<String[]> personsLine, PrintWriter writer) throws CustomException.InvalidPersonTypeException {

        for (String[] person : personsLine) {
            try {
                String personClass = person[0];
                String ID = person[1];
                String name = person[2];
                String email = person[3];
                String department = person[4];

                switch (personClass) {
                    case "S":
                        person person1 = new students(personClass, ID, name, email, department);
                        personList.add(person1);
                        break;

                    case "F":
                        person person2 = new academicMembers(personClass, ID, name, email, department);
                        personList.add(person2);
                        break;

                    default:
                        writer.println("Invalid Person Type");
                        throw new CustomException.InvalidPersonTypeException(personClass);

                }
            }catch (CustomException.InvalidPersonTypeException e){
                //pass here
            }
        }

        // Populate personMap for quick access by ID
        for (person p : personList){
            this.personMap.put(p.getID(),p);
        }
    }

    /*
     * Loads departments from file lines, linking each to its head of department.
     * Throws AcademicMemberNotFoundException if head of department is not found.
     */
    public void loadDepartmentsFromFile(List<String[]> departmentsLine, PrintWriter writer) throws CustomException.AcademicMemberNotFoundException{

        for (String[] department : departmentsLine) {
            String code = department[0];
            String name = department[1];
            String description = department[2];
            String codeOfheadOfDepartment = department[3];
            person headOfDepartment = null;

            // Search for academic member to assign as head of department
            for (person p : personList) {
                if (p instanceof academicMembers && p.getID().equals(codeOfheadOfDepartment)) {
                    headOfDepartment = p;
                    break;
                }
            }

            if (headOfDepartment == null) {
                writer.println("Academic Member Not Found with ID " + codeOfheadOfDepartment);

            }

            departments departmentobj = new departments(code,name,description,headOfDepartment);
            departmentsList.add(departmentobj);
        }
    }

    /*
     * Assigns instructors and enrolls students to courses from assignment file lines.
     * Throws exceptions if person or course not found.
     * Exceptions are caught to continue processing all assignments.
     */
    public void assignmentFromFile(List<String[]> assignmentLine, PrintWriter writer) throws CustomException.StudentNotFoundException ,
            CustomException.AcademicMemberNotFoundException, CustomException.CourseNotFoundException {

        for (String[] assignment1 : assignmentLine) {
            try {
            String personType = assignment1[0];
            String personID = assignment1[1];
            String courseCode = assignment1[2];

            switch (personType) {

                case "F":

                    academicMembers correctInstructor = null;
                    // Find academic member with matching ID
                    for (person p : personList) {
                        if (p instanceof academicMembers && p.getID().equals(personID)) {
                            correctInstructor = (academicMembers) p;
                            break;
                        }
                    }

                    if (correctInstructor == null) {
                        writer.println("Academic Member Not Found with ID " + personID);
                        throw new CustomException.AcademicMemberNotFoundException("Academic Member Not Found with ID " + personID);
                    }


                    courses course1 = coursesMap.get(courseCode);

                    if (course1 == null) {
                        writer.println("Course " + courseCode + " Not Found");
                        throw new CustomException.CourseNotFoundException("Course " + courseCode + " Not Found");
                    }


                    course1.setInstructor(correctInstructor);
                    break;

                case "S":
                    students correctStudent = null;
                    // Find student with matching ID
                    for (person p : personList) {
                        if (p instanceof students && p.getID().equals(personID)) {
                            correctStudent = (students) p;
                            break;
                        }
                    }

                    if (correctStudent == null) {
                        writer.println("Student Not Found with ID " + personID);
                        throw new CustomException.StudentNotFoundException("Student Not Found with ID " + personID);
                    }

                    courses course2 = coursesMap.get(courseCode);
                    if (course2 == null) {
                        writer.println("Course " + courseCode + " Not Found");
                        throw new CustomException.CourseNotFoundException("Course " + courseCode + " Not Found");
                    }


                    // Enroll student to course and add course to student's list
                    course2.enrollStudent(correctStudent);
                    (correctStudent).getCoursList().add(course2);
                    break;
            }
            } catch (CustomException.CourseNotFoundException |
                     CustomException.StudentNotFoundException |
                     CustomException.AcademicMemberNotFoundException e) {
                    // Log exceptions but continue processing next entries
            }
        }
    }

    /*
     * Processes grades from grade file lines, updates grade distributions and student records.
     * Throws exceptions if student, course, or grade is invalid.
     * Exceptions are caught to continue processing all grades.
     */
    public void calculateCourseAverage(List<String[]> gradeLine, PrintWriter writer) throws CustomException.StudentNotFoundException ,
            CustomException.CourseNotFoundException, CustomException.InvalidLetterGradeException {

        for (String[] grade : gradeLine) {
            try {
                String letterGrade = grade[0];
                String studentID = grade[1];
                String courseCode = grade[2];

                // Get student by ID
                person person1 = personMap.get(studentID);
                if (person1 == null) {
                    writer.println("Student Not Found with ID " + studentID);
                    throw new CustomException.StudentNotFoundException("Student not found with ID " + studentID);
                }

                // Get course by code
                courses course1 = coursesMap.get(courseCode);
                if (course1 == null) {
                    writer.println("Course " + courseCode + " Not Found");
                    throw new CustomException.CourseNotFoundException("Course not found with code " + courseCode);
                }

                // Validate letter grade
                if (!course1.getGradeDistribution().containsKey(letterGrade)) {
                    writer.println("The grade " + letterGrade + " is not valid");
                    throw new CustomException.InvalidLetterGradeException("Invalid letter grade " + letterGrade);
                }

                // Update grade distribution count
                course1.getGradeDistribution().put(letterGrade, course1.getGradeDistribution().get(letterGrade) + 1);


                // Add grade to student's record
                if (person1 instanceof students) {
                    students s = (students) person1;
                    s.getPersonAndGradesMap().put(course1, letterGrade);
                } else {
                    // Defensive: search again in personList for student with matching ID
                    boolean found = false;
                    for (person person : personList) {
                        if (person instanceof students) {
                            students s = (students) person;
                            if (s.getID().equals(studentID)) {  // Eğer Students sınıfında getId varsa
                                s.getPersonAndGradesMap().put(course1, letterGrade);
                                found = true;
                                break;
                            }
                        }
                    }
                    if (!found) {
                        writer.println("Student Not Found with ID " + studentID);
                        throw new CustomException.StudentNotFoundException("Student not found with ID " + studentID);
                    }
                }
            } catch (CustomException.StudentNotFoundException | CustomException.CourseNotFoundException | CustomException.InvalidLetterGradeException e){
                // Log and continue to next grade entry
            }
        }
    }


// *********************** setter and getters ****************************

    public List<programs> getProgramsList() {
        return programsList;
    }
    public void setProgramsList(List<programs> programsList) {
        this.programsList = programsList;
    }

    public List<courses> getCoursList() {
        return coursList;
    }
    public void setCoursList(List<courses> coursList) {
        this.coursList = coursList;
    }

    public List<person> getPersonList() {
        return personList;
    }
    public void setPersonList(List<person> personList) {
        this.personList = personList;
    }

    public List<departments> getDepartmentsList() {
        return departmentsList;
    }
    public void setDepartmentsList(List<departments> departmentsList) {
        this.departmentsList = departmentsList;
    }

    public Map<String, person> getPersonMap() {
        return personMap;
    }
    public void setPersonMap(Map<String, person> personMap) {
        this.personMap = personMap;
    }

    public Map<String, courses> getCoursesMap() {
        return coursesMap;
    }
    public void setCoursesMap(Map<String, courses> coursesMap) {
        this.coursesMap = coursesMap;
    }
}
