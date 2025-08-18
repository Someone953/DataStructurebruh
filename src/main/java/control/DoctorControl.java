/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package control;

/**
 *
 * @author Ethan
 */

import adt.*;
import entity.Doctor;

public class DoctorControl {
    private ListInterface<Doctor> doctorList;

    public DoctorControl(ListInterface<Doctor> doctorList) {
        this.doctorList = doctorList;
    }

    public void addDoctor(Doctor doctor) {
        doctorList.add(doctor);
    }

    public String listAllDoctors() {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= doctorList.getNumberOfEntries(); i++) {
            sb.append(doctorList.getEntry(i)).append("\n");
        }
        return sb.toString();
    }

    public Doctor findDoctorById(String id) {
        for (int i = 1; i <= doctorList.getNumberOfEntries(); i++) {
            Doctor d = doctorList.getEntry(i);
            if (d.getId().equals(id)) return d;
        }
        return null;
    }

    public boolean updateSchedule(String id, String newSchedule) {
        Doctor d = findDoctorById(id);
        if (d != null) {
            d.setSchedule(newSchedule);
            return true;
        }
        return false;
    }

    // Report 1: List doctors by specialty
    public String listDoctorsBySpecialty(String specialty) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= doctorList.getNumberOfEntries(); i++) {
            Doctor d = doctorList.getEntry(i);
            if (d.getSpecialty().equalsIgnoreCase(specialty)) {
                sb.append(d).append("\n");
            }
        }
        return sb.length() > 0 ? sb.toString() : "No doctors found for " + specialty;
    }
    
}


