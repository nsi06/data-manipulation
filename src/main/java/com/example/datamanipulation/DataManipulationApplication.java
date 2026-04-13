package com.example.datamanipulation;


import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

public class DataManipulationApplication {

    public static void main(String[] args) {

        System.out.println("Data Manipulation Application is running...\n");

        List<Person> person = List.of(
                new Person("Navjeet", 48, "Engineer"),
                new Person("Arjan", 17, "Student"),
                new Person("Vihaan", 12, "Grammer")
        );

        DataStream<Person> ds = new DataStream<>(person);
        List<Map<String, Object>> projectedData = ds.projectData(List.of("Name", "Age"));
        System.out.println("Projected data...");
        for (Map<String,Object> item: projectedData) {
            System.out.println(item.get("Name") + " " + item.get("Age"));
        }

        System.out.println("\n");

        DataStream<Person> filteredDataStream = new DataStream<>(person);
        Predicate<Person> predicate = p -> p.getAge() > 15;
        DataStream<Person> filteredData = filteredDataStream.filterData(predicate);
        System.out.println("Filtered data...");
        for (Person p : filteredData.getData()) {
            System.out.println(p.getName() + " " + p.getAge() + " " + p.getProfession());
        }

        System.out.println("\n");

        DataStream<Person> aggregatedDataStream = new DataStream<>(person);
        Function<List<Double>, Double> aggregationFunction = values -> values.stream().mapToDouble(v -> v).average().orElse(0);
        Double averageAge = aggregatedDataStream.aggregatedData(aggregationFunction, "Age");
        System.out.println("Average age: " + averageAge);

    }

}
