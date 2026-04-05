import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {

        try {
            // Create a new list management system instance

            listManagementSystem lsm = new listManagementSystem();
            // Get the output file path from command-line arguments

            String outputFilePath = args[6];
            // Initialize PrintWriter for writing output to the specified file
            PrintWriter writer = new PrintWriter(outputFilePath);

            // Create a new student management system instance
            studentManagementSystem smsys = new studentManagementSystem();


            // Load all input files and data using the provided arguments and management system
            smsys.loadAllFiles(args, lsm, writer);

            // Call methods to process loaded data and generate outputs
            smsys.methodsCaller(lsm, writer);

            writer.close();
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}


class fileReader {

    public static List<String[]> readTxt(String input) {
        List<String[]> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(input))) {
            String line;
            while ((line = br.readLine()) != null) {
                data.add(line.split(",")); // Satırı virgülle ayır ve listeye ekle
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    }

}
