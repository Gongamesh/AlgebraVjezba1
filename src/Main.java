public class Main {
    public static void main(String[] args) {

        int sum;
        int digit;
        int number;
        int totalDigit;
        for (int i=0; i<10000; i++) {
            sum = 0;
            number = i;
            totalDigit = 0;
            while (number > 0) {
                totalDigit++;
                number /= 10;
            }
            number = i;
            while (number > 0) {
                digit = number % 10;
                sum += Math.pow(digit, totalDigit);
                number /= 10;
            }
            if (sum == i) {
                System.out.println(i);
            }
        }
    }
}
