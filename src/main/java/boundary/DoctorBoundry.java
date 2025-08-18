/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package boundary;
import control.*;
import entity.Doctor;
import entity.Schedule;
import adt.*;
/**
 *
 * @author Ethan
 */

/**
.
*/



import java.util.Scanner;

public class DoctorBoundry {
    private DoctorControl control;
    private Scanner scanner;

    public DoctorBoundry() {
        control = new DoctorControl();
        scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\nDoctor Management Module");
            System.out.println("1. Add Doctor");
            System.out.println("2. Update Doctor");
            System.out.println("3. Delete Doctor");
            System.out.println("4. View Doctor");
            System.out.println("5. Generate Specialty Summary Report");
            System.out.println("6. Generate Doctor Schedule Availability Report");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addDoctor();
                    break;
                case 2:
                    updateDoctor();
                    break;
                case 3:
                    deleteDoctor();
                    break;
                case 4:
                    viewDoctor();
                    break;
                case 5:
                    System.out.println(control.generateSpecialtySummaryReport());
                    break;
                case 6:
                    System.out.print("Enter day (e.g., Monday): ");
                    String day = scanner.nextLine();
                    System.out.println(control.generateScheduleAvailabilityReport(day));
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void addDoctor() {
        System.out.print("Enter Doctor ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Doctor Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Specialty: ");
        String specialty = scanner.nextLine();
        System.out.print("Enter Schedule (e.g., Monday 9-12,Tuesday 10-13): ");
        String[] schedule = scanner.nextLine().split(",");
        control.addDoctor(id, name, specialty, schedule);
        System.out.println("Doctor added successfully!");
    }

    private void updateDoctor() {
        System.out.print("Enter Doctor ID to update: ");
        String id = scanner.nextLine();
        System.out.print("Enter New Doctor Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter New Specialty: ");
        String specialty = scanner.nextLine();
        System.out.print("Enter New Schedule (e.g., Monday 9-12,Tuesday 10-13): ");
        String[] schedule = scanner.nextLine().split(",");
        if (control.updateDoctor(id, name, specialty, schedule)) {
            System.out.println("Doctor updated successfully!");
        } else {
            System.out.println("Doctor not found!");
        }
    }

    private void deleteDoctor() {
        System.out.print("Enter Doctor ID to delete: ");
        String id = scanner.nextLine();
        if (control.deleteDoctor(id)) {
            System.out.println("Doctor deleted successfully!");
        } else {
            System.out.println("Doctor not found!");
        }
    }

    private void viewDoctor() {
        System.out.print("Enter Doctor ID to view: ");
        String id = scanner.nextLine();
        Doctor doctor = control.getDoctor(id);
        if (doctor != null) {
            System.out.println(doctor.toString());
            System.out.println("Schedule:");
            ListInterface<Schedule> schedule = doctor.getSchedule();
            for (int i = 0; i < schedule.size(); i++) {
                System.out.println("  - " + schedule.get(i).toString());
            }
        } else {
            System.out.println("Doctor not found!");
        }
    }
}