/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package boundary;

/**
 *
 * @author Ethan
 */


import control.DoctorControl;
import entity.Doctor;
import java.util.Scanner;

public class DoctorBoundary {
    private DoctorControl doctorControl;
    private Scanner sc = new Scanner(System.in);

    public DoctorBoundary(DoctorControl doctorControl) {
        this.doctorControl = doctorControl;
    }

    public void run() {
        int choice;
        do {
            System.out.println("\n=== Doctor Management Module ===");
            System.out.println("1. List All Doctors");
            System.out.println("2. Add New Doctor");              // ✅ NEW
            System.out.println("3. Find Doctor by ID");
            System.out.println("4. Update Doctor Schedule");
            System.out.println("5. Report: List Doctors by Specialty");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println(doctorControl.listAllDoctors());
                    break;
                case 2:
                    addDoctorMenu(); // ✅ NEW
                    break;
                case 3:
                    System.out.print("Enter Doctor ID: ");
                    String id = sc.nextLine();
                    Doctor d = doctorControl.findDoctorById(id);
                    System.out.println(d != null ? d : "Doctor not found.");
                    break;
                case 4:
                    System.out.print("Enter Doctor ID: ");
                    String docId = sc.nextLine();
                    System.out.print("Enter new schedule: ");
                    String newSchedule = sc.nextLine();
                    boolean updated = doctorControl.updateSchedule(docId, newSchedule);
                    System.out.println(updated ? "Schedule updated." : "Doctor not found.");
                    break;
                case 5:
                    System.out.print("Enter specialty: ");
                    String specialty = sc.nextLine();
                    System.out.println(doctorControl.listDoctorsBySpecialty(specialty));
                    break;
            }
        } while (choice != 0);
    }

    // ===== Helper menu for adding doctor =====
    private void addDoctorMenu() {
        System.out.print("Enter Doctor ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialty: ");
        String specialty = sc.nextLine();

        System.out.print("Enter Schedule (e.g., Mon-Fri 9am-5pm): ");
        String schedule = sc.nextLine();

        Doctor newDoc = new Doctor(id, name, specialty, schedule);
        doctorControl.addDoctor(newDoc);

        System.out.println("Doctor added successfully.");
    }
}

