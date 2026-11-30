import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("WELCOME TO STUDENT GRADES MANAGEMENT SYSTEM");
        Scanner scan = new Scanner(System.in);
        ArrayList<Students> students = new ArrayList<>();
        while (true) {
            System.out.println("1. Input new student record.");
            System.out.println("2. Display the details of any student.");
            System.out.println("3. Update marks of any student.");
            System.out.println("4. Remove a student from the record.");
            System.out.println("5. Printing a summary report.");
            System.out.println("6. Exit");
            int stop = scan.nextInt();
            scan.nextLine();
            if (stop == 1) {
                System.out.println("Enter the name of the respective student:");
                String name = scan.nextLine();
                System.out.println("Enter the number of subjects:");
                ArrayList<Double> mark = new ArrayList<>();
                int i = scan.nextInt();
                for (int j = 0; j < i; j++) {
                    System.out.println("Enter the marks subject " + (j + 1) + ":");
                    if (scan.hasNextDouble()) {
                        double score = scan.nextDouble();
                        if (score >= 0 && score <= 100)
                            mark.add(score);
                        else {
                            scan.next();
                            System.out.println("Enter valid float numbers.");
                            j--;
                        }
                    } else {
                        scan.next();
                        System.out.println("Enter valid float numbers.");
                        j--;
                    }
                }
                students.add(new Students(name, mark));
            } else if (stop == 2) {
                System.out.println("Enter the name of the Student:");
                String inq = scan.nextLine();
                if (students.isEmpty()) {
                    System.out.println("No students added yet.");
                } else {
                    for (Students student : students) {
                        if (inq.equals(student.name)) {
                            System.out.println(student);
                            break;
                        }
                    }
                }
            } else if (stop == 3) {
                System.out.println("Enter the name of the Student whose info is required:");
                String inq = scan.nextLine();
                if (students.isEmpty()) {
                    System.out.println("No students added yet.");
                } else {
                    for (Students student : students) {
                        if (inq.equals(student.name)) {
                            student.marks.clear();
                            System.out.println("Enter the number of subjects:");
                            int i = scan.nextInt();
                            for (int j = 0; j < i; j++) {
                                System.out.println("Enter the marks subject " + (j + 1) + ":");

                                if (scan.hasNextDouble()) {
                                    double score = scan.nextDouble();
                                    if (score >= 0 && score <= 100)
                                        student.marks.add(score);
                                    else {
                                        scan.next();
                                        System.out.println("Enter valid float numbers.");
                                        j--;
                                    }
                                } else {
                                    scan.next();
                                    System.out.println("Enter valid float numbers.");
                                    j--;
                                }
                            }
                        }
                    }
                }
            } else if (stop == 4) {
                System.out.println("Enter the name of the Student whose info is to be deleted:");
                String inq = scan.nextLine();
                if (students.isEmpty()) {
                    System.out.println("No students added yet.");
                } else {
                    for (Students student : students) {
                        if (inq.equals(student.name)) {
                            students.remove(student);
                            break;
                        }
                    }
                }
            } else if (stop == 5) {
                if (students.isEmpty()) {
                    System.out.println("No students added yet.");
                } else {
                    double classTotal = 0;
                    int totalMarksCount = 0;
                    double highestScore = -1;
                    double lowestScore = 101;
                    String topStudent = "";
                    String lowStudent = "";

                    System.out.println("\n================ STUDENT SUMMARY REPORT ================");
                    System.out.printf("%-12s | %-20s | %-6s | %-6s | %-6s%n", "Name", "Marks", "Avg", "High", "Low");
                    System.out.println("--------------------------------------------------------");

                    for (Students s : students) {
                        if (s.marks.isEmpty())
                            continue;

                        double sum = 0;
                        double sHigh = Collections.max(s.marks);
                        double sLow = Collections.min(s.marks);

                        for (double m : s.marks) {
                            sum += m;
                            classTotal += m;
                            totalMarksCount++;

                            if (m > highestScore) {
                                highestScore = m;
                                topStudent = s.name;
                            }
                            if (m < lowestScore) {
                                lowestScore = m;
                                lowStudent = s.name;
                            }
                        }

                        double sAvg = sum / s.marks.size();
                        System.out.printf("%-12s | %-20s | %-6.2f | %-6.2f | %-6.2f%n", s.name, s.marks.toString(),
                                sAvg, sHigh, sLow);
                    }

                    System.out.println("--------------------------------------------------------");
                    System.out.println("Total Students : " + students.size());
                    System.out.printf("Class Average  : %.2f%n",
                            (totalMarksCount > 0 ? classTotal / totalMarksCount : 0));
                    System.out.printf("Highest Score  : %.2f (%s)%n", highestScore, topStudent);
                    System.out.printf("Lowest Score   : %.2f (%s)%n", lowestScore, lowStudent);
                    System.out.println("========================================================");
                }

            } else if (stop == 6)
                break;
            else {
                System.out.println("Enter a valid value(1-6)!");
            }
        }
    }
}