import java.util.Scanner;

public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int a=sc.nextInt();
        System.out.println("Enter Another Number");
        int b=sc.nextInt();
        int div=a/b;
        System.out.println("Division is: "+div);
        sc.close();
}
