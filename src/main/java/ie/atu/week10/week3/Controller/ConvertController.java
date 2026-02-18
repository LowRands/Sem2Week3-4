package ie.atu.week10.week3.Controller;

import ie.atu.week10.week3.service.ConvertService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/covert")
public class ConvertController {
    private final ConvertService ConvertService;

    public ConvertController(ConvertService ConvertService) {this.ConvertService = ConvertService;}
    @GetMapping("/currency")
    public ResponseEntity<?> Convert(@RequestParam int a, @RequestParam String b){
        if(a < 0){
            return ResponseEntity.badRequest().body("Converting negative numbers is not allowed");
        }
       double result = ConvertService.Convert(a, b);
        return ResponseEntity.ok(result);
    }

}
