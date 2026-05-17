import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            ArrayList<Person> list = new ArrayList<>();

            list.add(new Student(name));

            for (Person p : list) {
                p.show();
            }

        } catch (Exception e) {
            System.out.println("Error!");
        }

        sc.close();
    }
}