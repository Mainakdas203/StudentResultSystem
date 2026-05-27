import java.io.*;
import java.util.*;
public class Main {
    static final String StdReportCard="students.txt";
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = loadStudentsFromFile();

        while (true) {
            System.out.println("\nStudent Result Management System");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Sort Student by marks");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear newline

            if (choice == 1) {
                Student s = new Student();

                System.out.print("Enter Name: ");
                s.name = sc.nextLine();

                System.out.print("Enter Roll No: ");
                s.rollNo = sc.nextInt();

                System.out.print("Enter Marks: ");
                s.marks = sc.nextInt();
                sc.nextLine();
                s.percentage=s.marks;
                if(s.percentage>=90){
                    s.grade='A';
                } else if(s.percentage>=75){
                    s.grade='B';
                } else if(s.percentage>=50){
                    s.grade='C';
                } else{s. grade='F';}
                sc.nextLine(); // clear newline after marks
                students.add(s);
                saveStudentsToFile(students);
                System.out.println("Student added successfully.");

            } else if (choice == 2) {
                if (students.isEmpty()) {
                    System.out.println("No students found.");
                } else {
                    for (Student s : students) {
                        System.out.println("------------");
                        System.out.println("Name: " + s.name);
                        System.out.println("Roll No: " + s.rollNo);
                        System.out.println("Marks: " + s.marks);
                        System.out.println("Percentage: "+s.percentage);
                        System.out.println("Grade: "+s.grade);
                    }
                }
            } else if (choice == 3) {
                System.out.println("Enter Roll no to search");
                int searchRoll=sc.nextInt();
                sc.nextLine();
                boolean found =false;
                for (Student s : students) {
                    if(s.rollNo==searchRoll){
                System.out.println("Student found");
                System.out.println("Name: "+s.name+" Roll No: "+s.rollNo+" Marks: "+s.marks+
                        " Percentage: "+s.percentage +" Grade: "+s.grade );
                    found=true; break;
                    }
                } if(!found){
                    System.out.println("Student not found");
                }
            }       else if(choice ==4){
                if(students.isEmpty()){
                    System.out.println("No student found");
                } else{
                    students.sort((a,b)-> Integer.compare(b.marks, a.marks));
                    saveStudentsToFile(students);
                    System.out.println("Students sorted my marks successfully. ");
                } 
            }
            
            else if(choice==5){
                System.out.println("Exiting.....");
                break;
            } else { System.out.println("Invalid choice");
               }
        }
        sc.close();
    }   public static void saveStudentsToFile(ArrayList<Student>students){
        try (BufferedWriter bw=new BufferedWriter(new FileWriter(StdReportCard))){
            for (Student s: students) {
                bw.write(s.name+"|"+s.rollNo+"|"+ s.marks+"|"+s.percentage+"|"+s.grade);
                bw.newLine();
            }
        } catch (IOException e){
            System.out.println("Error saving file: "+e.getMessage());
        }}
         public static ArrayList<Student>loadStudentsFromFile(){
            ArrayList<Student> students=new ArrayList<>();
            File file=new File(StdReportCard);
            if(!file.exists()){
                return students;
            } try (BufferedReader br=new BufferedReader(new FileReader(file))){
                String line;
                while ((line=br.readLine())!=null){
                    String[] parts=line.split("\\|");
                    if(parts.length==5){
                        Student s=new Student();
                        s.name=parts[0]; s.rollNo=Integer.parseInt(parts[1]);
                        s.marks=Integer.parseInt(parts[2]);
                        s.percentage=Double.parseDouble(parts[3]);
                        s.grade=parts[4].charAt(0);
                        students.add(s);
                    }
                }
            }catch(IOException e){
                System.out.println("Error loading file: "+e.getMessage());
            } return students;
         }
}