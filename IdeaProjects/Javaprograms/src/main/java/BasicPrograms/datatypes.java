package BasicPrograms;

public class datatypes {
   static int num1=10,num2=9; //instance  global

    public static void main(String[] args) {
        // local static instance
        int num1=10,num2=9;
        System.out.println("main method output");
        datatypes obj=new datatypes();
        obj.addition();
        product(); //method call direct

    }
    public void addition(){  //instance or non static
        //  int num1=10,num2=9; // local
        System.out.println("sum"+"="+num1+num2);
    }

    public static void product(){
         num1=6;
         num2=5; //local
        System.out.println("Product"+num1*num2);
    }

}
