package ie.atu.week10.week3.service;

import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class ConvertService {
    public double Convert(int Amount, String Currency){
        switch (Currency.toLowerCase()){
            case "usd":
                return Amount * 1.18;
            case "eur":
                return Amount;
            case "gbp":
                return Amount * 0.87;
            case "jpy":
                return Amount * 181.97;
            case "nzd":
                return Amount * 1.97;
            case "zar":
                return Amount * 18.98;
            default:
                return 0;
        }
    }
    public double Distance(int DisAmount, String Distance){
        switch (Distance.toLowerCase()){
            case "km":
                return DisAmount;
            case "mile":
                return DisAmount * 0.60;
            case "yd":
                return DisAmount * 1093.61;
            case "meter":
                return DisAmount * 1000;
            case "feet":
                return DisAmount * 3280.84;
            case "inch":
                return DisAmount * 39370.08;
            case "cm":
                return DisAmount * 100000;
            default:
                return 0;
        }
    }
}
