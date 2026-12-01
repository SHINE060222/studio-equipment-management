package com.example.demo;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "borrows")
public class Borrow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "borrower_name")
    private String borrowerName;

    @Column(name = "device_id")
    private Long deviceId;

    private LocalDateTime borrowedAt;
    private LocalDateTime dueAt;
    private String status;

protected Borrow(){}
    public Borrow(String borrowerName, Long deviceId, LocalDateTime borrowedAt, LocalDateTime dueAt, String status){
        this.borrowerName = borrowerName;
        this.deviceId = deviceId;
        this.borrowedAt = borrowedAt;
        this.dueAt = dueAt;
        this.status =status;
    }

    public Long getId(){return id;}
    public String getBorrowerName(){return borrowerName;}
    public Long getDeviceId(){return deviceId;}
    public LocalDateTime getBorrowedAt(){return borrowedAt;}
    public LocalDateTime getDueAt(){return dueAt;}
    public String getStatus(){return status;}
}
