package ie.atu.week10.week3.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
    public int Addition(int a, int b) {
        return a + b;
    }
    public int Subtraction(int a, int b) {
        return a - b;
    }
    public int Multiply(int a, int b) {
        return a * b;
    }
    public int Divide(int a, int b) {
        return a / b;
    }
}
