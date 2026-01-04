package Calculator;
import java.math.BigInteger;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        UserInterface user1=new User();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Num 1");
        BigInteger inputNum1=new BigInteger(sc.nextLine());
        user1.setNum1(inputNum1.intValue());
        System.out.println("Enter Num 2");
        BigInteger inputNum2=new BigInteger(sc.nextLine());
        user1.setNum2(inputNum2.intValue());
        System.out.println("Enter Num 3");
        BigInteger inputNum3=new BigInteger(sc.nextLine());
        user1.setNum3(inputNum3.intValue());
        System.out.println("Enter Calculator Type");
        String inputCalculatorType=sc.nextLine();
        user1.setCalculatorType(inputCalculatorType);

         Calculator calculator=new Calculator();
        if(user1.getCalculatorType().equals("Adder") ){
            System.out.println("========user1======");
            Adder adder=new Adder(12345,user1);
            System.out.println("Override");
            user1.setAdder(adder);
            adder.compute();
            System.out.println("Overloaded");
            System.out.println(calculator.calculate(5));
            System.out.println(calculator.calculate(5,3));
            System.out.println(calculator.calculate(5,3,2));


        }
        else {
            Multiplier multiplier = new Multiplier(54321, user1);
            user1.setMultiplier(multiplier);
            multiplier.compute();
        }



        User user2=new User();
        Scanner sc2=new Scanner(System.in);
        System.out.println("Enter Num 1");
        BigInteger inputNum11=new BigInteger(sc.nextLine());
        user2.setNum1(inputNum11.intValue());
        System.out.println("Enter Num 2");
        BigInteger inputNum22=new BigInteger(sc.nextLine());
        user2.setNum2(inputNum22.intValue());
        System.out.println("Enter Num 3");
        BigInteger inputNum33=new BigInteger(sc.nextLine());
        user2.setNum3(inputNum33.intValue());
        System.out.println("Enter Calculator Type");
        String inputCalculatorType1=sc.nextLine();
        user2.setCalculatorType(inputCalculatorType1);



        if(user2.getCalculatorType().equals("Multiplier") ){
            System.out.println("========User2======");
            Multiplier multiplier = new Multiplier(54321, user2);
            System.out.println("Override");
            user2.setMultiplier(multiplier);
            multiplier.compute();
            System.out.println("Overloaded");
            System.out.println(calculator.calculate(5));
            System.out.println(calculator.calculate(5,3));
            System.out.println(calculator.calculate(5,3,2));

        }
        else{
            Adder adder = new Adder(12345, user1);
            user1.setAdder(adder);
            adder.compute();


        }
    }
}
