package com.re.session02.allsession2.Lesson5.service;

import com.re.session02.lesson5.model.Employee;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class EmployeeService {

    public List<Employee> getAll() {
        return List.of(
                new Employee("NV001","Nguyễn Thị Lan","Kế toán",15000000, date("2020-03-01"),"Đang làm"),
                new Employee("NV002","Trần Văn Hùng","Kỹ thuật",25000000, date("2019-07-15"),"Đang làm"),
                new Employee("NV003","Lê Minh Đức","Kinh doanh",18500000, date("2021-11-20"),"Nghỉ phép"),
                new Employee("NV004","Phạm Thu Hương","Kỹ thuật",22000000, date("2022-01-05"),"Đang làm"),
                new Employee("NV005","Hoàng Văn Nam","Kế toán",12000000, date("2023-06-10"),"Thử việc")
        );
    }

    public Employee findByCode(String code) {
        return getAll().stream()
                .filter(e -> e.getCode().equals(code))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("NV_NOT_FOUND:" + code));
    }

    public int sumTechSalary() {
        return getAll().stream()
                .filter(e -> e.getDept().equals("Kỹ thuật"))
                .mapToInt(Employee::getSalary)
                .sum();
    }

    private Date date(String d) {
        return java.sql.Date.valueOf(d);
    }
}