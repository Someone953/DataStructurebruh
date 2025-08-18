/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

/**
 *
 * @author Ethan
 */

import adt.*;
import entity.Doctor;

public class DoctorInitializer {
    public ListInterface<Doctor> initializeDoctors() {
        ListInterface<Doctor> dList = new ArrayList<>();

        dList.add(new Doctor("D001", "Dr. Ali", "Cardiology", "Mon-Fri 9am-5pm"));
        dList.add(new Doctor("D002", "Dr. Mei", "Dermatology", "Tue-Thu 10am-4pm"));
        dList.add(new Doctor("D003", "Dr. Kumar", "Neurology", "Mon, Wed, Fri 2pm-6pm"));

        return dList;
    }
}
