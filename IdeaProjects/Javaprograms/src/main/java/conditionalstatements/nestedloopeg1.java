package conditionalstatements;

public class nestedloopeg1 {
    public static void main(String[] args) {
        for(int i=1;i<=3;i++){  //outer loop     i=1

            for(int j=1;j<=i;j++){    //inner loop j=1.j=2 j=3
                System.out.print(i);
            }
            System.out.println();

        }
    }

}
