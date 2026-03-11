package com.klef.fsad.examm;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        DepartmentController dc = new DepartmentController();

        Department dept = new Department();

        dept.setName("Computer Science");
        dept.setDescription("Handles CSE Courses");
        dept.setDate(new Date());
        dept.setStatus("Active");

        dc.insertDepartment(dept);

        dc.deleteDepartment(dept.getId());
    }
}