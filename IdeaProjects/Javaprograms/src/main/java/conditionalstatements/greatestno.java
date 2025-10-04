package conditionalstatements;

public class greatestno {
    public static void main(String[] args) {
        int num1=10,num2=12,num3=15;
        if((num1>num2)&&(num1>num3)){
            System.out.println(num1+" is the greatest no");
        } else if ((num2>num1)&&(num2>num3)) {
            System.out.println(num2+" is the greatest no");
        }else {
            System.out.println(num3+" is the greatest no");
        }

    }



}
