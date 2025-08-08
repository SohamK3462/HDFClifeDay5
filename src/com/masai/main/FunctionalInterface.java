package com.masai.main;

import com.masai.entity.Employee;
import com.masai.entity.MathOperation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class FunctionalInterface {

    public static void main(String[] args) {
        MathOperation addition = new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a+b;
            }
        };

        MathOperation subtract = (int a, int b)-> a-b;

        MathOperation multiplication = new MathOperation() {
            @Override
            public int operate(int a, int b) {
                return a*b;
            }
        };

        MathOperation addd2 = Integer::sum;
        System.out.println(addd2.operate(3,4));

        System.out.println("Addition is "+addition.operate(2,3));
        System.out.println("Subtraction is "+subtract.operate(5,2));
        System.out.println("Multiplication is "+multiplication.operate(8,8));



        Consumer<String> printerr = (s)-> System.out.println(s);
        printerr.accept("Hellllooo helo");

        Function<Integer, String> concatInt = (n)->"Number -"+n;
        System.out.println(concatInt.apply(4));

        Supplier<Double> getRandomValue =()->Math.random();
        System.out.println(getRandomValue.get());

        Predicate<Integer> isEven = (n) ->n%2==0;
        System.out.println(isEven.test(4));
        System.out.println(isEven.test(7));


        List<String> names = List.of("Soham","Okm","eaty","Sohun");

        List<String> newNames = names
                .stream()
                .filter(n->n.startsWith("S"))
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());

        long nums = names
                .stream()
                        .filter(n->n.startsWith("S"))
                                .map(String::toUpperCase)
                                        .sorted()
                                                .count();
        System.out.println(nums);
        System.out.println(newNames);

        List<Integer> numbers = Arrays.asList(3,4,2,4);
        List<Integer> evenNumbers = numbers.stream()
                .filter(n->n%2==0)
                .collect(Collectors.toList());

        System.out.println(evenNumbers);

        List<Employee> empList = new ArrayList<>();
        Employee e1 = new Employee(2,"Soham","Dev",6700);
        Employee e3 = new Employee(4,"Arya","Backend",7888);
        Employee e2 = new Employee(7,"Avan","Dev",4343);
        empList.add(e1);
        empList.add(e2);
        empList.add(e3);
        List<String> developers = empList.stream()
                .filter(e->e.getRole().equals("Dev"))
                .map(Employee::getName)
                .collect(Collectors.toList());


        System.out.println(developers);


        List<String> words = Arrays.asList("Apple","Ant","Banana","Area");

        long count = words.stream()
                .filter(n->n.startsWith("A"))
                .count();

        System.out.println(count);


        List<Integer> numList =  Arrays.asList(3,4,3,2);
        List<Integer> unique = numList
                .stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println(unique);



        List<Employee> sorted = empList.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .collect(Collectors.toList());

        System.out.println(sorted);

    }

}
