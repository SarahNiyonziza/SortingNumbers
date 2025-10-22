package com.example.demo.Service;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class Controller {

    @GetMapping("/sort")
    public List<Integer> sortNumbers(@RequestParam(required = false) List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            numbers = Arrays.asList(10, 5, 3, 7); // default values
        }
        Collections.sort(numbers);
        return numbers;
    }

}