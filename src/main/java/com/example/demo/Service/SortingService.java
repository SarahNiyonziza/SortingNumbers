package com.example.demo.Service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SortingService {


    public List<Integer> bubbleSort(List<Integer> numbers) {
        for (int i = 0; i < numbers.size() - 1; i++) {
            for (int j = 0; j < numbers.size() - i - 1; j++) {
                if (numbers.get(j) > numbers.get(j + 1)) {
                    int temp = numbers.get(j);
                    numbers.set(j, numbers.get(j + 1));
                    numbers.set(j + 1, temp);
                }
            }
        }
        return numbers;
    }


    public List<Integer> selectionSort(List<Integer> numbers) {
        for (int i = 0; i < numbers.size(); i++) {
            int minIndex = i;
            for (int j = i + 1; j < numbers.size(); j++) {
                if (numbers.get(j) < numbers.get(minIndex)) {
                    minIndex = j;
                }
            }
            int temp = numbers.get(i);
            numbers.set(i, numbers.get(minIndex));
            numbers.set(minIndex, temp);
        }
        return numbers;
    }


    public List<Integer> quickSort(List<Integer> numbers) {
        if (numbers.size() <= 1) return numbers;
        int pivot = numbers.get(numbers.size() / 2);
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        List<Integer> equal = new ArrayList<>();

        for (int num : numbers) {
            if (num < pivot) left.add(num);
            else if (num > pivot) right.add(num);
            else equal.add(num);
        }

        List<Integer> result = new ArrayList<>();
        result.addAll(quickSort(left));
        result.addAll(equal);
        result.addAll(quickSort(right));
        return result;
    }
}