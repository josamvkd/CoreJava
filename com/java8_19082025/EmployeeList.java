package com.com.java8_19082025;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeList
{

    public static void main(String[] args)
    {

        List<Employee> employeeList = new ArrayList<Employee>();
        employeeList.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
        employeeList.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
        employeeList.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
        employeeList.add(new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
        employeeList.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
        employeeList.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
        employeeList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
        employeeList.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
        employeeList.add(new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
        employeeList.add(new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
        employeeList.add(new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
        employeeList.add(new Employee(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
        employeeList.add(new Employee(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
        employeeList.add(new Employee(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
        employeeList.add(new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
        employeeList.add(new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
        employeeList.add(new Employee(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));

        //1. How many male and female employees are there in the organization?
//        Map<String, Long> howManyMaleAndFemaleEmployees = employeeList.stream()
//                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
//        System.out.println("Male and female Employees in the organization");
//        System.out.println("*********************************************");
//        howManyMaleAndFemaleEmployees.forEach((key, value) -> {
//            System.out.println(key + " : " + value);
//        });
        //2. Print the name of all departments in the organization?
//        System.out.println("Name of all departments in the organization");
//        System.out.println("*******************************************");
//        employeeList.stream()
//                .map(Employee::getDepartment)
//                .distinct()
//                .forEach(System.out::println);
        //3. What is the average age of male and female employees?
//        System.out.println("Average age of male and female employees");
//        System.out.println("****************************************");
//        Map<String, Double> averageAgeOfMaleAndFemaleEmployees = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getAge)));
//        averageAgeOfMaleAndFemaleEmployees.forEach((key, value) -> {
//            System.out.println(key + " : " + value);
//        });
        //4. Get the details of highest paid employee in the organization?
//        System.out.println("Highest paid employee in the organization");
//        System.out.println("*****************************************");
//        Optional<Employee> highestPaidEmployee = employeeList.stream()
//                .max(Comparator.comparingDouble(Employee::getSalary));
//        Employee employee =highestPaidEmployee.get();
//        System.out.println("Employee's Name : "+employee.getName());
//        System.out.println("Employee's Department : "+employee.getDepartment());
//        System.out.println("Employee's Gender : "+employee.getGender());
//        System.out.println("Employee's Salary : "+employee.getSalary());
//        System.out.println("Employee's Year of Joining : "+employee.getYearOfJoining());
        //5. Get the names of all employees who have joined after 2015?
//        System.out.println("Get the names of all employees who have joined after 2015?");
//        System.out.println("**********************************************************");
//        employeeList.stream()
//                .filter(employee -> employee.getYearOfJoining()>2015)
//                .map(Employee::getName)
//                .distinct()
//                .forEach(System.out::println);
        //6. Count the number of employees in each department?
//        System.out.println("Count the number of employees in each department?");
//        System.out.println("*************************************************");
//        Map<String, Long> numberOfEmployeesInEachDepartment = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
//        numberOfEmployeesInEachDepartment.forEach((key, value) -> {
//            System.out.println(key + " : " + value);
//        });
        //7. What is the average salary of each department?
//        System.out.println("What is the average salary of each department?");
//        System.out.println("**********************************************");
//        Map<String, Double> averageSalaryOfEachDepartment = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
//        averageSalaryOfEachDepartment.forEach((key, value) -> {
//            System.out.println(key + " : " + value);
//        });
        //8. Get the details of youngest male employee in the product development department?
//        System.out.println("Get the details of youngest male employee in the product development department?");
//        System.out.println("********************************************************************************");
//        Optional<Employee> youngestMaleEmployeeWrap = employeeList.stream()
//                .filter(e -> e.getGender().equals("Male") && e.getDepartment().equals("Product Development"))
//                .min(Comparator.comparingInt(Employee::getAge));
//        if (youngestMaleEmployeeWrap.isPresent()) {
//            Employee youngestMaleEmployee = youngestMaleEmployeeWrap.get();
//            System.out.println("Employee's Name : " + youngestMaleEmployee.getName());
//            System.out.println("Employee's Age : " + youngestMaleEmployee.getAge());
//            System.out.println("Employee's Gender : " + youngestMaleEmployee.getGender());
//            System.out.println("Employee's Year Of Joining : " + youngestMaleEmployee.getYearOfJoining());
//        }
        //9. Who has the most working experience in the organization?
//        System.out.println("Who has the most working experience in the organization?");
//        System.out.println("********************************************************");
//        Optional<Employee> mostWorkingExperienceWrap = employeeList.stream().min(Comparator.comparing(Employee::getYearOfJoining));
//        Employee mostWorkingExperience =  mostWorkingExperienceWrap.get();
//        System.out.println("Employee's Name : " +mostWorkingExperience.getName());
//        System.out.println("Employee's Age : " +mostWorkingExperience.getAge());
//        System.out.println("Employee's Year of Joining : " +mostWorkingExperience.getYearOfJoining());
//        System.out.println("Employee's Department : " +mostWorkingExperience.getDepartment());
//        System.out.println("Employee's Gender : " +mostWorkingExperience.getGender());
//        System.out.println("Employee's Salary : " +mostWorkingExperience.getSalary());
        //10. How many male and female employees are there in the sales and marketing team?
//        System.out.println("How many male and female employees are there in the sales and marketing team?");
//        System.out.println("*****************************************************************************");
//        Map<String, Long> howManyMaleAndFemaleEmployeesInSalesAndMarketingTeam =
//                employeeList.stream()
//                        .filter(e->e.getDepartment().equals("Sales And Marketing"))
//                        .collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
//        howManyMaleAndFemaleEmployeesInSalesAndMarketingTeam.forEach((key,value) -> {
//            System.out.println(key+" : "+value);
//        });
        //11. What is the average salary of male and female employees?
//        System.out.println("What is the average salary of male and female employees?");
//        System.out.println("********************************************************");
//        Map<String, Double> averageSalaryOfMaleAndFemaleEmployees = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getSalary)));
//        averageSalaryOfMaleAndFemaleEmployees.forEach((key, value) -> {
//            System.out.println(key + " : " + value);
//        });
        //12. List down the names of all employees in each department?
//        System.out.println("List down the names of all employees in each department?");
//        System.out.println("********************************************************");
//        Map<String, List<String>> namesOfAllEmployeesInEachDepartment =
//                employeeList.stream()
//                        .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getName, Collectors.toList())));
//        namesOfAllEmployeesInEachDepartment.forEach((key, value) -> {
//            System.out.println("========================");
//            System.out.println(key);
//            System.out.println("========================");
//            value.forEach(System.out::println);
//        });
        //13. What is the average salary and total salary of the whole organization?
//        System.out.println("What is the average salary and total salary of the whole organization?");
//        System.out.println("**********************************************************************");
//        DoubleSummaryStatistics averageSalaryAndTotalSalary = employeeList.stream().collect(Collectors.summarizingDouble(Employee::getSalary));
//        System.out.println("Average Salary : "+averageSalaryAndTotalSalary.getAverage());
//        System.out.println("Total Salary : "+averageSalaryAndTotalSalary.getSum());
        //14. Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years.
//        System.out.println("Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years.");
//        Map<Boolean, List<Employee>> youngerAndOlderEmployees = employeeList.stream().collect(Collectors.partitioningBy(e -> e.getAge() > 25));
//        youngerAndOlderEmployees.forEach((key, value) -> {
//            if (key) {
//                System.out.println("Employees older than 25 years");
//                value.forEach(System.out::println);
//            } else {
//                System.out.println("Employees younger or equal to 25");
//                value.forEach(System.out::println);
//            }
//        });

        //15. Who is the oldest employee in the organization? What is his age and which department he belongs to?
//        System.out.println("Who is the oldest employee in the organization? What is his age and which department he belongs to?");
//        System.out.println("***************************************************************************************************");
//        Optional<Employee> oldestEmployeeWrap = employeeList.stream().max(Comparator.comparing(Employee::getAge));
//        Employee oldestEmployee = oldestEmployeeWrap.get();
//        System.out.println("Employee's Name : "+oldestEmployee.getName());
//        System.out.println("Employee's Age : "+oldestEmployee.getAge());
//        System.out.println("Employee's Department : "+oldestEmployee.getDepartment());
    }

}
