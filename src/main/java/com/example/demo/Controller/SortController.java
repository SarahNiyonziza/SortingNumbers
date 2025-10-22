package com.example.demo.Controller;

import org.example.sortingapi.model.NumberData;
import org.example.sortingapi.service.SortingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class SortingController {

    private final SortingService sortingService;


    private List<NumberData> numbers = new ArrayList<>();
    private int counter = 1;

    @Autowired
    public SortingController(SortingService sortingService) {
        this.sortingService = sortingService;



    }


    @PostMapping("/numbers")
    public NumberData addNumber(@RequestBody NumberData data) {
        data.setId(counter++);
        numbers.add(data);
        return data;
    }

    @GetMapping("/numbers")
    public List<NumberData> getAllNumbers() {
        return numbers;
    }


    @PutMapping("/numbers/{id}")
    public NumberData updateNumber(@PathVariable int id, @RequestBody NumberData newData) {
        for (NumberData n : numbers) {
            if (n.getId() == id) {
                n.setValue(newData.getValue());
                return n;
            }
        }
        return null;
    }


    @DeleteMapping("/numbers/{id}")
    public String deleteNumber(@PathVariable int id) {
        numbers.removeIf(n -> n.getId() == id);
        return "Deleted successfully!";
    }


    @GetMapping("/sort")
    public List<Integer> sortNumbers(@RequestParam String algorithm) {
        List<Integer> values = new ArrayList<>();
        for (NumberData n : numbers) {
            values.add(n.getValue());
        }

        switch (algorithm.toLowerCase()) {
            case "bubble": return sortingService.bubbleSort(values);
            case "selection": return sortingService.selectionSort(values);
            case "quick": return sortingService.quickSort(values);
            default: return values;
        }
    }
}