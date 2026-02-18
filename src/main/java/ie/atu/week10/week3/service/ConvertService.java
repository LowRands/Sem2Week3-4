package ie.atu.week10.week3.service;

import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class ConvertService {
    public double Convert(int a, String b){
        switch (b.toLowerCase()){
            case "usd":
                return a * 1.18;
            case "eur":
                return a;
            case "gbp":
                return a * 0.87;
            case "jpy":
                return a * 181.97;
            case "nzd":
                return a * 1.97;
            case "zar":
                return a * 18.98;
            default:
                return 0;
        }
    }
}
