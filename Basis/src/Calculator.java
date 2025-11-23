public class Calculator {
    //加法
    public double add(double a,double b){
        return a+b;
    }
    //减法
    public double subtract(double a,double b){
        return a-b;
    }
    //乘法
    public double multiply(double a,double b){
        return a*b;
    }
    //除法（处理除数为0的情况）
    public double divide(double a,double b){
        if(b==0){
           System.out.println("除数不能为0");
            return 0;
        }
        return a/b;

    }

    public static class CalculatorTest{
        public static void main(String[] args) {
            Calculator calculator = new Calculator();
            System.out.println("5+3="+calculator.add(5, 3));
            System.out.println("5-3="+calculator.subtract(5, 3));
            System.out.println("5*3="+calculator.multiply(5, 3));
            System.out.println("5/3="+calculator.divide(5, 3));
        }
    }

}
