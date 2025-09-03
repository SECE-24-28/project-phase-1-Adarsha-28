import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Integer id,age;
        String name,gender,admitted_status,contact,cause;
        PatientDetails pd;
        PatientDetails pdarr[] = new PatientDetails[100];

        int ch,patientCount=0;
        do{
            System.out.println("\nPatient Management System");
            System.out.println("1.Add Patient details");
            System.out.println("2.View Patient details");
            System.out.println("3.Exit");
            System.out.println("Enter Choice: ");
            ch = Integer.parseInt(sc.nextLine());

            switch(ch){
                case 1:
                    System.out.print("Enter No of Patients: ");
                    int size = Integer.parseInt(sc.nextLine());
                    for(int i=0;i<size;i++){
                        System.out.println("\nEnter the Patient "+(i+1)+" data:");
                        System.out.print("Patient id: ");
                        id = Integer.parseInt(sc.nextLine());
                        System.out.print("Patient name: ");
                        name = sc.nextLine();
                        System.out.print("Patient age: ");
                        age = Integer.parseInt(sc.nextLine());
                        System.out.print("Gender: ");
                        gender = sc.nextLine();
                        System.out.print("Admitted_status(Yes/No): ");
                        admitted_status = sc.nextLine();
                        System.out.print("Contact no: ");
                        contact = sc.nextLine();
                        System.out.print("Cause: ");
                        cause = sc.nextLine();
                        pd = new PatientDetails(id, name, age, gender, admitted_status, contact, cause);
                        pdarr[patientCount++] = pd;
                        details(pd);
                    }
                    System.out.println("\nPatients Added Succesfuly\n");
                    break;
                case 2:
                    System.out.println("\n-------------------------------------------------------------------------------------------------\nPatient Details:");
                    System.out.println("|ID     |NAME             |AGE  |GENDER  |ADMITTED STATUS |CONTACT       |CAUSE ");
                    System.out.println("-------------------------------------------------------------------------------------------------");
                    File file = new File("PatientDetails.txt");
                    if (!file.exists()) {
                        System.out.println( "No patient records found.\n");
                    }
                    else {
                        try{
                            Scanner scan = new Scanner(file);
                            while (scan.hasNextLine()) {
                                String line = scan.nextLine();
                                System.out.println(line);
                            }
                            scan.close();
                        }
                        catch (FileNotFoundException e) {
                            e.printStackTrace();
                        }
                    }
                    break;
                case 3:
                    System.out.println("Closing Patient Details..");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }while(ch!=3);

        sc.close();
    }
    public static void details(PatientDetails pd) {
        try {
            FileWriter fw = new FileWriter("PatientDetails.txt",true);
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter pw = new PrintWriter(bw);
            pw.println(pd);
            pw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}

