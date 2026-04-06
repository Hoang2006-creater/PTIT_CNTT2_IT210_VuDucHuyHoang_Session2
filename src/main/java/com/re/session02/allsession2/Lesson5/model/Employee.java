package com.re.session02.allsession2.Lesson5.model;


import java.util.Date;

public class Employee {
    private String code;
    private String name;
    private String dept;
    private int salary;
    private Date joinDate;
    private String status;

    public Employee(String code, String name, String dept, int salary, Date joinDate, String status) {
        this.code = code;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.joinDate = joinDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Date getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(Date joinDate) {
        this.joinDate = joinDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}