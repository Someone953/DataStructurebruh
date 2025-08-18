/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package control;
import adt.ArrayList;
import adt.ListInterface;
import dao.DoctorDAO;
import entity.Doctor;
import entity.Schedule;
import utility.DateUtils;

/**
 *
 * @author Ethan
 */


   


public class DoctorControl {
    private DoctorDAO doctorDAO;

    public DoctorControl() {
        doctorDAO = new DoctorDAO();
    }

    public void addDoctor(String id, String name, String specialty, String[] scheduleInputs) {
        ListInterface<Schedule> schedule = new ArrayList<>();
        for (String input : scheduleInputs) {
            String[] parts = input.trim().split("\\s+");
            if (parts.length == 2 && DateUtils.isValidSchedule(parts[0], parts[1])) {
                String day = parts[0];
                int startHour = Integer.parseInt(parts[1].split("-")[0]);
                int endHour = Integer.parseInt(parts[1].split("-")[1]);
                schedule.add(new Schedule(day, startHour, endHour));
            }
        }
        Doctor doctor = new Doctor(id, name, specialty, schedule);
        doctorDAO.addDoctor(doctor);
    }

    public Doctor getDoctor(String id) {
        return doctorDAO.getDoctor(id);
    }

    public boolean updateDoctor(String id, String name, String specialty, String[] scheduleInputs) {
        Doctor doctor = doctorDAO.getDoctor(id);
        if (doctor != null) {
            ListInterface<Schedule> schedule = new ArrayList<>();
            for (String input : scheduleInputs) {
                String[] parts = input.trim().split("\\s+");
                if (parts.length == 2 && DateUtils.isValidSchedule(parts[0], parts[1])) {
                    String day = parts[0];
                    int startHour = Integer.parseInt(parts[1].split("-")[0]);
                    int endHour = Integer.parseInt(parts[1].split("-")[1]);
                    schedule.add(new Schedule(day, startHour, endHour));
                }
            }
            doctor.setName(name);
            doctor.setSpecialty(specialty);
            doctor.setSchedule(schedule);
            return true;
        }
        return false;
    }

    public boolean deleteDoctor(String id) {
        return doctorDAO.removeDoctor(id);
    }

    public String generateSpecialtySummaryReport() {
        StringBuilder report = new StringBuilder();
        report.append("Specialty Summary Report\n");
        report.append("=======================\n");
        ListInterface<Doctor> doctors = doctorDAO.getAllDoctors();
        ListInterface<String> specialties = new ArrayList<>();
        ListInterface<Integer> doctorCounts = new ArrayList<>();
        ListInterface<Integer> totalHours = new ArrayList<>();

        // Collect unique specialties
        for (int i = 0; i < doctors.size(); i++) {
            String specialty = doctors.get(i).getSpecialty();
            if (!specialtiesContains(specialties, specialty)) {
                specialties.add(specialty);
            }
        }

        // Calculate counts and hours per specialty
        for (int i = 0; i < specialties.size(); i++) {
            String specialty = specialties.get(i);
            int count = 0;
            int hours = 0;
            for (int j = 0; j < doctors.size(); j++) {
                Doctor doctor = doctors.get(j);
                if (doctor.getSpecialty().equals(specialty)) {
                    count++;
                    ListInterface<Schedule> schedule = doctor.getSchedule();
                    for (int k = 0; k < schedule.size(); k++) {
                        Schedule s = schedule.get(k);
                        hours += s.getEndHour() - s.getStartHour();
                    }
                }
            }
            doctorCounts.add(count);
            totalHours.add(hours);
        }

        // Generate report
        for (int i = 0; i < specialties.size(); i++) {
            report.append("Specialty: ").append(specialties.get(i)).append("\n");
            report.append("  - Number of Doctors: ").append(doctorCounts.get(i)).append("\n");
            report.append("  - Total Scheduled Hours: ").append(totalHours.get(i)).append("\n");
        }
        return report.toString();
    }

    public String generateScheduleAvailabilityReport(String day) {
        StringBuilder report = new StringBuilder();
        report.append("Doctor Schedule Availability Report (").append(day).append(")\n");
        report.append("===========================================\n");
        ListInterface<Doctor> doctors = doctorDAO.getAllDoctors();
        boolean found = false;
        for (int i = 0; i < doctors.size(); i++) {
            Doctor doctor = doctors.get(i);
            ListInterface<Schedule> schedule = doctor.getSchedule();
            for (int j = 0; j < schedule.size(); j++) {
                if (schedule.get(j).getDay().equalsIgnoreCase(day)) {
                    if (!found) {
                        found = true;
                    }
                    report.append("Doctor: ").append(doctor.getName()).append(" (").append(doctor.getSpecialty()).append(")\n");
                    report.append("  - ").append(schedule.get(j).toString()).append("\n");
                    break;
                }
            }
        }
        if (!found) {
            report.append("No doctors available on ").append(day).append("\n");
        }
        return report.toString();
    }

    private boolean specialtiesContains(ListInterface<String> specialties, String specialty) {
        for (int i = 0; i < specialties.size(); i++) {
            if (specialties.get(i).equals(specialty)) {
                return true;
            }
        }
        return false;
    }
}