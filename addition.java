import java.util.Scanner;

public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a Number:");
	int a=sc.nextInt();
	System.out.println("Enter Another Number");
	int b=sc.nextInt();
	int sum=a+b;
	System.out.println("Sum is: "+sum);
	sc.close();
}
