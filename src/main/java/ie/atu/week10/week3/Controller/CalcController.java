package ie.atu.week10.week3.Controller;

import ie.atu.week10.week3.service.CalculatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Calc")
public class CalcController {
    private final CalculatorService calculatorService;

    public CalcController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }
    @GetMapping("/Divide")
    public ResponseEntity<?> Divide(@RequestParam int a, @RequestParam int b) {
        if(b == 0){
            return ResponseEntity.badRequest().body("Division by zero is not allowed");
        }
        int result =  calculatorService.Divide(a, b);
        return ResponseEntity.ok(result);
    }
    @GetMapping("Multiply")
    public ResponseEntity<?> Multiply(@RequestParam int a, @RequestParam int b) {
    int result = calculatorService.Multiply(a, b);
    return ResponseEntity.ok(result);
    }
    @GetMapping("/Subtraction")
    public ResponseEntity<?> Subtraction(@RequestParam int a, @RequestParam int b) {
        int result = calculatorService.Subtraction(a, b);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/Addition")
    public ResponseEntity<Integer> Addition(@RequestParam int a, @RequestParam int b) {
        int result =  calculatorService.Addition(a, b);
        return ResponseEntity.ok(result);
    }
}
