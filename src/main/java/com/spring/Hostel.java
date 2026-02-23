//Create example with Student and Hostel classes using SpEL.
package com.spring;

import org.springframework.stereotype.Component;

@Component
public class Hostel {

    private String hostelName = "ABC Boys Hostel";
    private int rooms = 100;

    public String getHostelName() {
        return hostelName;
    }

    public int getRooms() {
        return rooms;
    }
}
