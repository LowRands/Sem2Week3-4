package ie.atu.week10.week3.Controller;

import ie.atu.week10.week3.service.CalculatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calc")
public class CalcController {
    private final CalculatorService calculatorService;

    public CalcController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }
    @GetMapping("/add")
    public ResponseEntity<Integer> add(@RequestParam int a, @RequestParam int b) {
        int result =  calculatorService.add(a, b);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/divide")
    public ResponseEntity<?> divide(@RequestParam int a, @RequestParam int b) {
        if(b == 0){
            return ResponseEntity.badRequest().body("Division by zero is not allowed");
        }
        int result =  calculatorService.divide(a, b);
        return ResponseEntity.ok(result);
    }
    @GetMapping("multiply")
    public ResponseEntity<?> multiply(@RequestParam int a, @RequestParam int b) {
    int result = calculatorService.mul(a, b);
    return ResponseEntity.ok(result);
    }
    @GetMapping("/sub")
    public ResponseEntity<?> sub(@RequestParam int a, @RequestParam int b) {
        int result = calculatorService.sub(a, b);
        return ResponseEntity.ok(result);
    }
}
