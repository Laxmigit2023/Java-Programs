package BasicPrograms;

public class additionOfTwoNumbers {
  //  int num1,num2;  //instance variables
    static int num1,num2;// static variables
       public static void main(String[] args) {

//          final int a=5;
//          a=a+5;




        int a=5;
        int b=a++;   // b=a then a=a+1
        System.out.println("value of b="+b+"  &" + " value of a=" +a);
        //new value of a=6
        int d=++a;  // a=a=1 then b=a; d=7
        System.out.println("value of d="+d+" & " + " value of a=" +a);

        int c=10;
        int e=c--;
        System.out.println("value of e="+e+"  &" + " value of c=" +c);
        int f=--c;
        System.out.println("value of c="+c+"  &" + " value of f=" +f);

        }
    }
    //addition method
//    public  static void addition() {
//       // int num1 = 10, num2 = 5;  //loacal variables
//
//     //   int sum = num1 + num2;
//       // System.out.println("The sum of two numbers=" + sum);
//    }
//        //subtraction
//        public static void sub(){
//      //  int diff=num1-num2;
//       // System.out.println("The difference of two numbers="+diff);
//
//    }








