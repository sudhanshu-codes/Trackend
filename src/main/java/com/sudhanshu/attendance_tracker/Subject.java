package com.sudhanshu.attendance_tracker;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int totalClasses;
    private int attendedClasses;

    public double getAttendancePercentage() {
        if (totalClasses == 0) return 0;
        return ((double) attendedClasses / totalClasses) * 100;
    }
}