import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WordFrequency
{
    public static void main(String[] args)

    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        // Split the sentence into words
        String[] words = sentence.split(" ");

        // Create HashMap
        HashMap<String, Integer> frequency = new HashMap<>();

        // Count frequency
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

        // Display result
        System.out.println("\nWord Frequencies:");

        for(Map.Entry<String, Integer> entry : frequency.entrySet())
        {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        sc.close();
    }
}