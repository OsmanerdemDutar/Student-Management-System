import java.io.PrintWriter;

/*
 * Grade interface ensures implementing classes
 * provide a method to calculate and print the average grade.
 */
public interface Grade {

    //Calculates the average grade and writes it using the given PrintWriter.
    void calculateAverageGrade(PrintWriter writer);

}
