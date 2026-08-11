import java.util.*;

class Calculator {
    int divide(int a, int b) throws Exception{
        if (a < 0 || b < 0) {
            throw new Exception("Operand cannot be nagative!");
        }
        else if (b == 0){
            throw new Exception("Division by Zero Error!");
        }

        return a / b;
    }
}

public class Q5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
            int n = in.nextInt();
            int p = in.nextInt();
            Calculator myCalculator = new Calculator();
            try {
                int ans = myCalculator.divide(n, p);
                System.out.println(ans);
            }
            catch (Exception e) {
                System.out.println(e.getMessage());
            }
        in.close();
    }
}