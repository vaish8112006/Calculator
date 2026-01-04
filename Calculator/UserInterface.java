package Calculator;

public interface UserInterface {
    public void setNum1(int num1) ;
    public int getNum2();
    public void setNum2(int num2);

    public int getNum3() ;

    public void setNum3(int num3);

    public int getNum1();
    public String getCalculatorType() ;

    public void setCalculatorType(String calculatorType) ;

    public Adder getAdder() ;
    public void setAdder(Adder adder);

    public Multiplier getMultiplier() ;

    public void setMultiplier(Multiplier multiplier) ;
}
