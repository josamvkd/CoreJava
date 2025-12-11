package com.com.java8_17092025;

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
//        Map<String, Long> howManyMaleAndFemaleEmployees =
//                employeeList.stream()
//                        .collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
//        howManyMaleAndFemaleEmployees.forEach((key,value) ->{
//            System.out.println(key+ " : "+value);
//        });
        //2. Print the name of all departments in the organization?
//        employeeList.stream()
//                .map(Employee::getDepartment)
//                .distinct()
//                .forEach(System.out::println);
        //3. What is the average age of male and female employees?
//        Map<String, Double> averageAgeOfMaleAndFemaleEmployees =
//                employeeList.stream()
//                        .collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getAge)));
//        averageAgeOfMaleAndFemaleEmployees.forEach((key,value) ->{
//            System.out.println(key+ " : "+value);
//        });
        //4. Get the details of highest paid employee in the organization?
//        Optional<Employee> highestPaidEmployeeOpt = employeeList.stream().max(Comparator.comparing(Employee::getSalary));
//        Employee highestPaidEmployee = highestPaidEmployeeOpt.get();
//        System.out.println(highestPaidEmployee.getName());
//        System.out.println(highestPaidEmployee.getDepartment());
//        System.out.println(highestPaidEmployee.getSalary());
        //5. Get the names of all employees who have joined after 2015?
//        employeeList.stream()
//                .filter(e ->e.yearOfJoining > 2015)
//                .map(Employee::getName)
//                .distinct()
//                .forEach(System.out::println);
        //6. Count the number of employees in each department?
//        Map<String, Long> numberOfEmployeesInEachDepartment =
//                employeeList.stream().distinct().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
//        numberOfEmployeesInEachDepartment.forEach((key, value) -> {
//            System.out.println(key + " : " + value);
//        });
        //7. What is the average salary of each department?
//        Map<String, Double> averageSalaryOfEachDepartment =
//                employeeList.stream().distinct()
//                        .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
//        averageSalaryOfEachDepartment.forEach((key, value) -> {
//            System.out.println(key + " : " + value);
//        });
        //8. Get the details of youngest male employee in the product development department?
//        Optional<Employee> youngestMaleEmployeeOpt =
//                employeeList.stream()
//                        .filter(e -> Objects.equals(e.getDepartment(), "Product Development") && Objects.equals(e.getGender(),"Male"))
//                .min(Comparator.comparing(Employee::getAge));
//        if(youngestMaleEmployeeOpt.isPresent()){
//            Employee youngestMaleEmployee = youngestMaleEmployeeOpt.get();
//            System.out.println(youngestMaleEmployee.getName());
//            System.out.println(youngestMaleEmployee.getGender());
//            System.out.println(youngestMaleEmployee.getDepartment());
//            System.out.println(youngestMaleEmployee.getAge());
//        }
        //9. Who has the most working experience in the organization?
//        Optional<Employee> mostWorkingExperienceWrap =employeeList.stream().min(Comparator.comparing(Employee::getYearOfJoining));
//        Employee mostWorkingExperience = mostWorkingExperienceWrap.get();
//        System.out.println("Name : "+mostWorkingExperience.getName());
//        System.out.println("Age : "+mostWorkingExperience.getAge());
//        System.out.println("Year Of Joining : "+mostWorkingExperience.getYearOfJoining());
//        System.out.println("Department : "+mostWorkingExperience.getDepartment());
//        System.out.println("Gender : "+mostWorkingExperience.getGender());
        //10. How many male and female employees are there in the sales and marketing team?
//        Map<String, Long> maleAndFemaleEmployeesInTheSalesAndMarketingTeam =
//                employeeList.stream()
//                        .filter(employee -> Objects.equals(employee.getDepartment(), "Sales And Marketing"))
//                        .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
//        maleAndFemaleEmployeesInTheSalesAndMarketingTeam.forEach((key, value) -> {
//            System.out.println(key + " : " + value);
//        });
        //11. What is the average salary of male and female employees?
//        Map<String, Double> averageSalaryOfMaleAndFemaleEmployees =
//                employeeList.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.averagingDouble(Employee::getSalary)));
//        averageSalaryOfMaleAndFemaleEmployees.forEach((key,value) ->{
//            System.out.println(key+ " : " +value);
//        });
        //12. List down the names of all employees in each department?
//        Map<String, List<String>> namesOfAllEmployeesInEachDepartment =
//                employeeList.stream()
//                        .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getName, Collectors.toList())));
//        namesOfAllEmployeesInEachDepartment.forEach((key, value) -> {
//            System.out.println(key);
//            System.out.println("---------------------");
//            value.forEach(System.out::println);
//            System.out.println("---------------------");
//        });
        //13. What is the average salary and total salary of the whole organization?
//        DoubleSummaryStatistics averageSalaryAndTotalSalary = employeeList.stream().collect(Collectors.summarizingDouble(Employee::getSalary));
//        System.out.println("Average Salary : "+averageSalaryAndTotalSalary.getAverage());
//        System.out.println("Total Salary : "+averageSalaryAndTotalSalary.getSum());
        //14. Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years.
//        Map<Boolean, List<Employee>> youngerOrEqual = employeeList.stream()
//                .collect(Collectors.partitioningBy(employee -> employee.getAge() > 25));
//        youngerOrEqual.forEach((key,value) ->{
//            if(key){
//                System.out.println("Employees older than 25 years");
//                value.forEach(System.out::println);
//            }
//            else{
//                System.out.println("Employees younger or equal to 25");
//                value.forEach(System.out::println);
//            }
//        });
        //15. Who is the oldest employee in the organization? What is his age and which department he belongs to?
//        Optional<Employee> oldestEmployeeInTheOrganizationWrap = employeeList.stream().max(Comparator.comparing(Employee::getAge));
//        Employee oldestEmployeeInTheOrganization = oldestEmployeeInTheOrganizationWrap.get();
//        System.out.println("Name : "+oldestEmployeeInTheOrganization.getName());
//        System.out.println("Age : "+oldestEmployeeInTheOrganization.getAge());
//        System.out.println("Department : "+oldestEmployeeInTheOrganization.getDepartment());
    }

}
