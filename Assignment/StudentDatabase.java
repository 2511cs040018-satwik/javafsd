import java.util.HashMap;
import java.util.Map;

public class StudentDatabase
{
    public static void main(String[] args)
    {
        // Student Database
        HashMap<String, String> students = new HashMap<>();

        students.put("101", "Satwik");
        students.put("102", "Rahul");
        students.put("103", "Ravi");
        students.put("104", "Kiran");

        System.out.println("----- Student Database -----");

        for(Map.Entry<String, String> entry : students.entrySet())
        {
            System.out.println("Roll No : " + entry.getKey()
                    + "  Name : " + entry.getValue());
        }

        // Word Frequency Count
        System.out.println("\n----- Word Frequency Count -----");

        String sentence = "java python java c java python";

        String[] words = sentence.split(" ");

        HashMap<String, Integer> frequency = new HashMap<>();

        for(String word : words)
        {
            if(frequency.containsKey(word))
            {
                frequency.put(word, frequency.get(word) + 1);
            }
            else
            {
                frequency.put(word, 1);
            }
        }

        for(Map.Entry<String, Integer> entry : frequency.entrySet())
        {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}