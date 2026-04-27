package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Storage {
    
    public static ArrayList<Employee> readContent() {
        try {
            return tryReadContent();
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage());
            return new ArrayList<>();
        }
    }
    private static ArrayList<Employee> tryReadContent() throws FileNotFoundException {
        ArrayList<Employee> empList = new ArrayList<>();
        File file = new File("dolgozok_keves.txt");
        try(Scanner sc = new Scanner(file, "utf-8")) {
            while(sc.hasNext()) {
                String line = sc.nextLine();
                String[] lineArray = line.split(";");
                // System.out.print(lineArray[0]);
                // System.out.print(" ");
                // System.out.println(lineArray[8]);
                Employee emp = new Employee();
                emp.setId(Integer.parseInt(lineArray[0]));
                emp.setName(lineArray[1]);
                emp.setMotherName(lineArray[2]);
                emp.setCity(lineArray[3]);
                emp.setAddress(lineArray[4]);
                emp.setSalary(Double.parseDouble(lineArray[5]));
                emp.setPremium(Double.parseDouble(lineArray[6]));
                emp.setEntry(LocalDate.parse(lineArray[7]));
                emp.setBirth(LocalDate.parse(lineArray[8]));
                emp.setBirthPlace(lineArray[9]);
                empList.add(emp);
            }
        }
        return empList;
    }
}
