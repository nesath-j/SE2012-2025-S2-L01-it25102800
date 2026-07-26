import java.util.Scanner;

public class Marks {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

      
        System.out.print("Enter the number of students in the class (n): ");
        int n = scanner.nextInt();

       
        double[][] marks = new double[n][3];
        boolean[][] isMarkSet = new boolean[n][3];

        int choice = 0;

        
        while (choice != 6) {
            System.out.println("\n---MAIN MENU---");
            System.out.println("1. Add student marks");
            System.out.println("2. Update student mark");
            System.out.println("3. Get average for a subject");
            System.out.println("4. Get average for a student");
            System.out.println("5. Get total mark of a student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");
            
            choice = scanner.nextInt();
            System.out.println(); 

            switch (choice) {
                
                case 1: // Add
                    System.out.print("Enter Student ID (1 to " + n + "): ");
                    int studentID1 = scanner.nextInt();

                    if (studentID1 < 1 || studentID1 > n) {
                        System.out.println("\nInvalid Student ID!");
                    } else {
                        int index = studentID1 - 1;
                        System.out.print("Enter Mathematics mark: ");
                        marks[index][0] = scanner.nextDouble();
                        isMarkSet[index][0] = true;

                        System.out.print("Enter Chemistry mark: ");
                        marks[index][1] = scanner.nextDouble();
                        isMarkSet[index][1] = true;

                        System.out.print("Enter Physics mark: ");
                        marks[index][2] = scanner.nextDouble();
                        isMarkSet[index][2] = true;

                        System.out.println("\nMarks added successfully!");
                    }
                    break;

                case 2: // Update 
                    System.out.print("Enter Student ID (1 to " + n + "): ");
                    int studentID2 = scanner.nextInt();

                    System.out.print("Enter Subject ID (1-Maths, 2-Chem, 3-Phys): ");
                    int subjectID2 = scanner.nextInt();

                    if (studentID2 < 1 || studentID2 > n || subjectID2 < 1 || subjectID2 > 3) {
                        System.out.println("\nInvalid Student ID or Subject ID!");
                    } else {
                        System.out.print("Enter new mark: ");
                        marks[studentID2 - 1][subjectID2 - 1] = scanner.nextDouble();
                        isMarkSet[studentID2 - 1][subjectID2 - 1] = true;
                        System.out.println("\nMark updated successfully!");
                    }
                    break;

                case 3: // Average for a subject
                    System.out.print("Enter Subject ID (1-Maths, 2-Chem, 3-Phys): ");
                    int subjectID3 = scanner.nextInt();

                    if (subjectID3 < 1 || subjectID3 > 3) {
                        System.out.println("\nInvalid Subject ID!");
                    } else {
                        double sum = 0;
                        int count = 0;
                        int subIndex = subjectID3 - 1;

                        for (int i = 0; i < n; i++) {
                            if (isMarkSet[i][subIndex]) {
                                sum += marks[i][subIndex];
                                count++;
                            }
                        }

                        if (count == 0) {
                            System.out.println("\nNo marks entered yet for this subject.");
                        } else {
                            System.out.println("\nAverage mark for Subject " + subjectID3 + ": " + (sum / count));
                        }
                    }
                    break;

                case 4: // Average for a student
                    System.out.print("Enter Student ID (1 to " + n + "): ");
                    int studentID4 = scanner.nextInt();

                    if (studentID4 < 1 || studentID4 > n) {
                        System.out.println("\nInvalid Student ID!");
                    } else {
                        int sIndex = studentID4 - 1;
                        double sum = 0;
                        int count = 0;

                        for (int j = 0; j < 3; j++) {
                            if (isMarkSet[sIndex][j]) {
                                sum += marks[sIndex][j];
                                count++;
                            }
                        }

                        if (count == 0) {
                            System.out.println("\nNo marks entered yet for this student.");
                        } else {
                            System.out.println("\nAverage mark for Student " + studentID4 + ": " + (sum / count));
                        }
                    }
                    break;

                case 5: // Total mark for a student
                    System.out.print("Enter Student ID (1 to " + n + "): ");
                    int studentID5 = scanner.nextInt();

                    if (studentID5 < 1 || studentID5 > n) {
                        System.out.println("\nInvalid Student ID!");
                    } else {
                        int sIndex = studentID5 - 1;
                        double total = marks[sIndex][0] + marks[sIndex][1] + marks[sIndex][2];
                        System.out.println("\nTotal mark for Student " + studentID5 + ": " + total);
                    }
                    break;

                case 6: // Exit
                    System.out.println("Exiting...\n");
                    break;

                default:
                    System.out.println("\nInvalid choice! Please select a number from 1 to 6.");
            }
        }

        scanner.close();
    }
}
