package Calculator;

import javax.xml.transform.Result;

public class Adder extends Calculator implements AdderInterface{



    public Adder( int calculatorId,UserInterface user){
        this.setCalculatorId(calculatorId);
        this.setUser(user);

    }

    @Override
    public void compute(){
        int result=this.getUser().getNum1()*getUser().getNum2() *getUser().getNum3();
        System.out.println("Result:"+result);
    }


}
