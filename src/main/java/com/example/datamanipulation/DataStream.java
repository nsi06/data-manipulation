package com.example.datamanipulation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class DataStream<T> {
    private List<Person> data;

    public DataStream(List<Person> data) {
        this.data = data;
    }

    public List<Person> getData() {
        return data;
    }

    public List<Map<String, Object>> projectData(List<String> keys) {
        return data.stream().map(d -> {
            Map<String, Object> projectedMap = new HashMap<>();
            for (String key : keys) {
                try {
                    projectedMap.put(key, d.getClass().getDeclaredMethod("get" + key).invoke(d));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return projectedMap;
        }).collect(Collectors.toList());
    }

    public DataStream<Person> filterData(Predicate<Person> predicate) {
        List<Person> filteredData = data.stream().filter(predicate).toList();
        return new DataStream<>(filteredData);

    }

    public Double aggregatedData(Function<List<Double>, Double> aggregationFunction, String age) {
        List<Double> values = data.stream().map(d -> {
            try {
                Object value = d.getClass().getDeclaredMethod("get" + age).invoke(d);
                if (value instanceof Number) {
                    return ((Number) value).doubleValue();
                } else {
                    return 0.0;
                }
            }
            catch (Exception e) {
                e.printStackTrace();
                return 0.0;
            }
        }).toList();

        return aggregationFunction.apply(values);

    }
}
