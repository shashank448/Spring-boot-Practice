package com.example.SpringBootConceptsPractice.Java8StreamPractice;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Practice1 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);

        List<Integer> uniqueNumbers = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(entry -> entry.getKey()).collect(Collectors.toList());

        Map<Integer, Long> collect = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        for(Map.Entry<Integer, Long> entry: collect.entrySet()){
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
        collect.entrySet().stream().filter(entry -> entry.getValue()==1).map(entry -> entry.getKey()).collect(Collectors.toList());
        System.out.println(uniqueNumbers);


        // Remove duplicates from the list and print the unique numbers
        List<Integer> collect1 = numbers.stream().distinct().collect(Collectors.toList());
        collect1.forEach(System.out::println);

        //Find frequency of each element.
        Map<Integer, Long> collect2 = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        for(Map.Entry<Integer, Long> entry: collect2.entrySet()){
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
        // Find duplicate elements.
        List<Integer> collect3 = collect2
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
        for(Integer num: collect3){
            System.out.println(num);
        }

        // Sort list ascending / descending.
        List<Integer> collect4 = numbers.stream().sorted().collect(Collectors.toList());
        collect4.forEach(System.out::println);
        List<Integer> collect5 = numbers.stream().sorted((a, b) -> b - a).collect(Collectors.toList());
        collect5.forEach(System.out::println);

        // Find second highest number.
        Integer secondHighest = numbers
                .stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);

        // Find max and min element.
        Integer max = numbers.stream().max(Integer::compareTo).orElse(null);
        Integer i = numbers.stream().max((a, b) -> a - b).orElse(null);
        System.out.println(max+" "+i);
        Integer min = numbers.stream().min(Integer::compareTo).orElse(null);
        //Convert List<String> to uppercase.
            List<String> strings = Arrays.asList("hello", "world", "java", "stream");
            List<String> uppercaseStrings = strings.stream()
                    .map(String::toUpperCase) // .map(a->a.toUpperCase())
                    .collect(Collectors.toList());
            uppercaseStrings.forEach(System.out::println);
        //Count strings starting with a specific letter.
        long count = strings.stream()
                .filter(s -> s.startsWith("h"))
                .count();

        //Find sum of all numbers.
        int sum = numbers.stream().mapToInt(Integer::intValue).sum();

        //Check if any element matches condition (anyMatch, allMatch, noneMatch).
        boolean anyMatch = numbers.stream().anyMatch(n -> n > 5);
        boolean allMatch = numbers.stream().allMatch(n -> n > 0);
        boolean noneMatch = numbers.stream().noneMatch(n -> n < 0);

        System.out.println(anyMatch+" "+allMatch+" "+noneMatch);

        //Group employees by department.
        List<Employee> employees = Arrays.asList(
                new Employee(1,"Alice", "HR",1000)
        ,new Employee(2,"Bob", "IT",2000),
                new Employee(3,"Charlie", "HR",1500),
                new Employee(4,"David", "IT",2500)
        );
        Map<String, List<Employee>> groupByDept = employees.stream().collect(Collectors.groupingBy(e -> e.getDepartment()));
        groupByDept.forEach((dept, empList) -> {
            System.out.println("Department: " + dept);
            empList.forEach(emp -> System.out.println(emp.getName()));
        });

        //Count Employees in Each Department
        Map<String, Long> groupByDeptCount = employees.stream().collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.counting()));

        // Calculate Total Salary by Department
        employees.stream().collect(Collectors.groupingBy(e->e.getDepartment(), Collectors.summingDouble(e -> e.getSalary()))).forEach((dept, totalSalary) -> {
            System.out.println("Department: " + dept + ", Total Salary: " + totalSalary);
        });

        // Average Salary by Department
        employees.stream().collect(Collectors.groupingBy(e->e.getDepartment(), Collectors.averagingDouble(e->e.getSalary()))).forEach((dept, employeeAvgSalary)-> System.out.println("Department: "+dept+", Average Salary: "+employeeAvgSalary));

        // Get Highest Paid Employee in Each Department
        Map<String, Optional<Employee>> maxSalEmployeeByDept = employees.stream().collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.maxBy((e1, e2) -> (int) (e1.getSalary() - e2.getSalary()))));
        for(Map.Entry<String, Optional<Employee>> entry: maxSalEmployeeByDept.entrySet()){
            System.out.println("Department: "+entry.getKey()+", Highest Paid Employee: "+entry.getValue().map(Employee::getName).orElse("None"));
        }

        String input = "swiss";

        Character result = input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,   // preserve order
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println(result);

        List<Integer> list1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6);

        List<Integer> merged = Stream.concat(list1.stream(), list2.stream())
                .distinct()
                .collect(Collectors.toList());

        System.out.println(merged);

        Map<Integer, Employee> employeeMap =
                employees.stream()
                        .collect(Collectors.toMap(
                                Employee::getId,      // key mapper
                                emp -> emp            // value mapper
                        ));

        List<String> words = Arrays.asList("Java", "Spring", "Microservices", "API");

        String longest = words.stream()
                .max(Comparator.comparing(String::length))
                .orElse(null);

        System.out.println(longest);

    }
}
