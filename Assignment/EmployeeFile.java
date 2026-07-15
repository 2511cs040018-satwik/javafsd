import java.io.File;
import java.io.FileReader;

public class EmployeeFile {
    public static void main(String[] args) {
        try {
            File file = new File("employee.txt");
            FileReader reader = new FileReader(file);

            System.out.println("Employee file opened successfully");

        } catch (Exception e) {
            System.out.println("Employee file not found");
        }
    }   
}