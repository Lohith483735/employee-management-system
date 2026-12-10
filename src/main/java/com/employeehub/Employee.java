package com.employeehub;
import jakarta.persistence.*;
@Entity
public class Employee {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false,length=100) public String name;
 @Column(nullable=false,unique=true,length=254) public String email;
 @Column(nullable=false,length=100) public String department;
 @Column(nullable=false,length=100) public String title;
}