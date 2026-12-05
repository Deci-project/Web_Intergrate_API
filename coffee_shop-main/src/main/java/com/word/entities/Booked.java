package com.word.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name = "tb_booked")
public class Booked {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String phoneNumber;
    private String email;
    private String bookingDate;
    private String bookingTime;
    private Integer persons;
    
    // Constructors
    public Booked() {}
    
    public Booked(int i, String name, String phoneNumber, String email, 
                  String bookingDate, String bookingTime, Integer persons) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.persons = persons;
    }
    
    // MANUAL GETTERS - Required for Thymeleaf
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
    public String getBookingDate() { return bookingDate; }
    public String getBookingTime() { return bookingTime; }
    public Integer getPersons() { return persons; }
    
    // MANUAL SETTERS - Required for form binding
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setEmail(String email) { this.email = email; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }
    public void setBookingTime(String bookingTime) { this.bookingTime = bookingTime; }
    public void setPersons(Integer persons) { this.persons = persons; }
    
    @Override
    public String toString() {
        return "Booked{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                ", bookingDate='" + bookingDate + '\'' +
                ", bookingTime='" + bookingTime + '\'' +
                ", persons=" + persons +
                '}';
    }
}