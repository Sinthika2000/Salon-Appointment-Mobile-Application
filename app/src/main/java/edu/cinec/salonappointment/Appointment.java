package edu.cinec.salonappointment;

public class Appointment {
    private String service;
    private String date;
    private String time;
    private double amount;

    // Default constructor required for Firebase
    public Appointment() {
    }
    public Appointment(String service, String date, String time, double amount) {
        this.service = service;
        this.date = date;
        this.time = time;
        this.amount = amount;
    }

    // Getter methods (add them as needed)
    public String getService() {
        return service;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public double getAmount() {
        return amount;
    }
    }

