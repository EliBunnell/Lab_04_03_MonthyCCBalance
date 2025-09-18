public class Main {
    public static void main(String[] args) {

        int num = 5000;
        double interestRate = 0.17;
        double oneMonth = num * interestRate;
        double twoMonth = oneMonth * 2.0;

        System.out.println("Interest rate after one month is " + oneMonth);
        System.out.println("Interest rate after two month is " + twoMonth);

    }

}
