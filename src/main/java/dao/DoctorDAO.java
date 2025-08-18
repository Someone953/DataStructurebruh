/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;
import adt.*;
import entity.Doctor;
import entity.Schedule;
/**
 *
 * @author Ethan
 */



public class DoctorDAO {
    private ListInterface<Doctor> doctors;

    public DoctorDAO() {
        doctors = new ArrayList<>();
        // Initialize with sample data
        ListInterface<Schedule> schedule1 = new ArrayList<>();
        schedule1.add(new Schedule("Monday", 9, 12));
        schedule1.add(new Schedule("Wednesday", 14, 17));
        doctors.add(new Doctor("D001", "Dr. Alice Smith", "Cardiology", schedule1));

        ListInterface<Schedule> schedule2 = new ArrayList<>();
        schedule2.add(new Schedule("Tuesday", 10, 13));
        schedule2.add(new Schedule("Thursday", 15, 18));
        doctors.add(new Doctor("D002", "Dr. Bob Johnson", "Pediatrics", schedule2));
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    public Doctor getDoctor(String id) {
        for (int i = 0; i < doctors.size(); i++) {
            Doctor doctor = doctors.get(i);
            if (doctor.getId().equals(id)) {
                return doctor;
            }
        }
        return null;
    }

    public boolean removeDoctor(String id) {
        Doctor doctor = getDoctor(id);
        if (doctor != null) {
            return doctors.remove(doctor);
        }
        return false;
    }

    public ListInterface<Doctor> getAllDoctors() {
        return doctors;
    }
}