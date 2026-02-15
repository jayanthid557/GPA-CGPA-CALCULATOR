import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== GPA / CGPA Calculator ===");
        System.out.println("1. Calculate Semester GPA (from subjects)");
        System.out.println("2. Calculate CGPA (from multiple semester GPAs + credits)");
        System.out.println("3. Exit");
        System.out.print("Enter your choice (1-3): ");
        
        int choice = sc.nextInt();
        sc.nextLine(); 
        
        switch (choice) {
            case 1:
                calculateSemesterGPA(sc);
                break;
                
            case 2:
                calculateCGPAFromSemesters(sc);
                break;
                
            case 3:
                System.out.println("Goodbye!");
                break;
                
            default:
                System.out.println("Invalid choice. Please run again.");
        }
        
        sc.close();
    }
    
    // Option 1: Semester GPA from individual subjects
    private static void calculateSemesterGPA(Scanner sc) {
        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();
        
        double totalGradePoints = 0;
        int totalCredits = 0;
        
        for (int i = 1; i <= subjects; i++) {
            System.out.printf("Subject %d: \n", i);
            System.out.print("  Grade point (e.g. 8.5): ");
            double gp = sc.nextDouble();
            
            System.out.print("  Credits: ");
            int credits = sc.nextInt();
            
            totalGradePoints += gp * credits;
            totalCredits += credits;
        }
        
        if (totalCredits == 0) {
            System.out.println("Error: Total credits cannot be zero.");
            return;
        }
        
        double gpa = totalGradePoints / totalCredits;
        System.out.printf("\nSemester GPA = %.2f\n", gpa);
    }
    
    // Option 2: CGPA from per-semester GPA + credits
    private static void calculateCGPAFromSemesters(Scanner sc) {
        System.out.print("Enter number of semesters completed: ");
        int semesters = sc.nextInt();
        
        double totalWeighted = 0;
        int grandTotalCredits = 0;
        
        for (int sem = 1; sem <= semesters; sem++) {
            System.out.printf("\nSemester %d:\n", sem);
            System.out.print("  Semester GPA: ");
            double sgpa = sc.nextDouble();
            
            System.out.print("  Total credits this semester: ");
            int credits = sc.nextInt();
            
            totalWeighted += sgpa * credits;
            grandTotalCredits += credits;
        }
        
        if (grandTotalCredits == 0) {
            System.out.println("Error: Total credits cannot be zero.");
            return;
        }
        
        double cgpa = totalWeighted / grandTotalCredits;
        System.out.printf("\nYour CGPA = %.2f\n", cgpa);
    }
}