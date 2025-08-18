/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;

public class Doctor {
    private String id;
    private String name;
    private String specialty;
    private String schedule;

    public Doctor(String id, String name, String specialty, String schedule) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
        this.schedule = schedule;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
    public String getSchedule() { return schedule; }

    public void setSchedule(String schedule) { this.schedule = schedule; }

    @Override
    public String toString() {
        return id + " - " + name + " (" + specialty + ") | " + schedule;
    }
}

