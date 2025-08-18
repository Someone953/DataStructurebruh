/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;

/**
 *
 * @author Ethan
 */


public class Schedule {
    private String day;
    private int startHour;
    private int endHour;

    public Schedule(String day, int startHour, int endHour) {
        this.day = day;
        this.startHour = startHour;
        this.endHour = endHour;
    }

    public String getDay() {
        return day;
    }

    public int getStartHour() {
        return startHour;
    }

    public int getEndHour() {
        return endHour;
    }

    @Override
    public String toString() {
        return day + " " + startHour + ":00-" + endHour + ":00";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Schedule)) return false;
        Schedule other = (Schedule) obj;
        return day.equals(other.day) && startHour == other.startHour && endHour == other.endHour;
    }
}