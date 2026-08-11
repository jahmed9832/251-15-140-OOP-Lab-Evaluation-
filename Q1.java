import java.util.*;

public class Q1{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        double hour = input.nextDouble();
        double hrate = input.nextDouble();

        double pay = hour * hrate;

        System.out.printf("Total Pay: %.2f\n",pay);

    }
}