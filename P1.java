//Charunee Chailert (Diana)
//692115008
//692115008@cmu.ac.th

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Vector;

public class P1 {
    public static void main(String[] args) throws FileNotFoundException {
        if (args.length < 2) {
            System.out.println("Usage: java P1 <-n|-f|-l> <csv file>");
            return;
        }
        if (!args[0].equals("-n") && !args[0].equals("-f") && !args[0].equals("-l")) {
            System.out.println("Usage: java P1 <-n|-f|-l> <csv file>");
            return;
        }

        Scanner input = new Scanner(new File(args[1]), "UTF-8");
        Vector<Student> students = new Vector<>();

        for (int i = 0; i < 7 && input.hasNextLine(); i++) {
            input.nextLine();
        }
        while (input.hasNextLine()) {
            String line = input.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(",");
            int id = Integer.parseInt(parts[1].trim());
            String fname = parts[2].trim();
            String lname = parts[3].trim();
            Student s = new Student(id, fname, lname);
            students.add(s);
        }

        for (int i = 0; i < students.size() - 1; i++) {
            for (int j = 0; j < students.size() - 1 - i; j++) {
                Student a = students.get(j);
                Student b = students.get(j + 1);

                if (args[0].equals("-n")) {
                    if (a.getID() > b.getID()) {
                        Student temp = students.get(j);
                        students.set(j, students.get(j + 1));
                        students.set(j + 1, temp);
                    }
                }

                if (args[0].equals("-f")) {
                    if (a.getFirstName().compareTo(b.getFirstName()) > 0) {
                        Student temp = students.get(j);
                        students.set(j, students.get(j + 1));
                        students.set(j + 1, temp);
                    }
                }

                if (args[0].equals("-l")) {
                    if (a.getLastName().compareTo(b.getLastName()) > 0) {
                        Student temp = students.get(j);
                        students.set(j, students.get(j + 1));
                        students.set(j + 1, temp);
                    }
                }
            }
        }
        for (int i = 0; i < students.size(); i++) {
            Student st = students.get(i);
            System.out.println(st.getID() + " " + st.getFirstName() + " " + st.getLastName());
        }
        input.close();
    }
}
