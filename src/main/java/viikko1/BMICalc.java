package viikko1;

import java.math.BigDecimal;

public class BMICalc {
    public double calculateBMI(double height, double weight) {
        if (height <= 0 || weight <= 0) {
            return -1;

        }
        //https://sentry.io/answers/round-a-number-to-n-decimal-places-in-java/
        BigDecimal bd = new BigDecimal(weight / (height * height));
        bd = bd.setScale(1, java.math.RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
    public String getBMICategoryString(double height, double weight) {
        double bmi = calculateBMI(height, weight);
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal weight";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
        }
}
