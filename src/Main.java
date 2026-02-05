import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Integer> digits = new ArrayList<Integer>();
        for (int i=0; i<10000; i++) {
            int sum = 0;
            int number = i;
            while (number > 0) {
                digits.add(number%10);
                number /= 10;
            }

            for (int digit : digits) {
                sum += Math.pow(digit, digits.size());
            }

            if (sum == i) {
                System.out.println(i);
            }
            digits.clear();
        }
    }
}