/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Ethan
 */
import dao.DoctorInitializer;
import adt.*;
import control.DoctorControl;
import boundary.DoctorBoundary;
import entity.Doctor;

public class HospitalMain {
    public static void main(String[] args) {
        // 1. Initialize doctors (DAO)
        DoctorInitializer di = new DoctorInitializer();
        ListInterface<Doctor> doctors = di.initializeDoctors();

        // 2. Create Control (logic) and Boundary (menu)
        DoctorControl dc = new DoctorControl(doctors);
        DoctorBoundary db = new DoctorBoundary(dc);

        // 3. Start interaction
        db.run();
    }
}
