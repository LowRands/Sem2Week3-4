package ie.atu.week10.week3.Controller;

import ie.atu.week10.week3.service.ConvertService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/Convert")
public class ConvertController {
    private final ConvertService ConvertService;

    public ConvertController(ConvertService ConvertService) {this.ConvertService = ConvertService;}
    @GetMapping("/Currency")
    public ResponseEntity<?> Convert(@RequestParam int Amount, @RequestParam String Currency){
        if(Amount < 0){
            return ResponseEntity.badRequest().body("Converting negative numbers is not allowed");
        }
       double result = ConvertService.Convert(Amount, Currency);
        return ResponseEntity.ok(result);
    }
    @GetMapping("/Distance")
    public ResponseEntity<?> Distance(@RequestParam int Amount, @RequestParam String Distance){
        if(Amount < 0){
            return ResponseEntity.badRequest().body("Converting negative numbers is not allowed");
        }
        double result = ConvertService.Distance(Amount, Distance);
        return ResponseEntity.ok(result);
    }

}
