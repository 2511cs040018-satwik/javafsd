public class NestedIf {
    public static void main(String[] args) {

        int marks = 95;

        if (marks >= 90) {
            System.out.println("Distinction");
        } else {
            if (marks < 40) {
                System.out.println("Fail");
            } else {
                System.out.println("Pass");
            }
        }

    }
}