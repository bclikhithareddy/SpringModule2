//Create example with Student and Hostel classes using SpEL.
package com.spring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    @Value("101")
    private int id;

    @Value("Rahul")
    private String name;

    @Value("#{hostel.hostelName}")
    private String hostelName;

    @Value("#{hostel.rooms}")
    private int totalRooms;

    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Hostel Name: " + hostelName);
        System.out.println("Total Rooms: " + totalRooms);
    }
}