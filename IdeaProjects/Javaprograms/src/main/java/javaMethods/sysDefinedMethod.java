package javaMethods;

import java.util.Scanner;

public class sysDefinedMethod {
  //  Scanner sc=new Scanner(System.in);

    static int num1=10,num2=7;
    // maximum number--user defined
    public  void max(){  // instance method/non static method
      //  int num1=10,num2=7;
        if(num1>num2) {
            System.out.println(num1 + "Is the greater number");
        }else{
            System.out.println(num2 + "Is the greater number");
        }
    }
    // maximum number--system defined
    public static void maximum(){ // static method
      //  int num1=10,num2=7;
        int max=Math.max(num1,num2); // system defined method
        System.out.println("The greater number is :"+max);

    }

    public static void main(String[] args) {
        System.out.println();
        sysDefinedMethod obj=new sysDefinedMethod();
        //classname objname=new classname();
        maximum(); // system defined method call
        obj.max(); // User defined method call


    }


}
