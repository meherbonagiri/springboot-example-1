package com.sts.boot.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Employee {
    private int empId;

    private String name;
    private String roll;
    private float exp;
    private String skills;
}
