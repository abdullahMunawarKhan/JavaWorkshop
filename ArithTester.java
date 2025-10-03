import java.util.Scanner;

class ArithTester{
	
	static int add(int a,int b){
		return a+b;
	}
	
	public static void main(String s[]){
		//static data
		/*
		int c=add(15,45);
		c=add(c,100);
		System.out.println(c);
		*/
		
		//user input
		Scanner sc=new Scanner(System.in);
		System.out.print("enter a :");
		int a=sc.nextInt();
		System.out.print("enter b :");
		int b=sc.nextInt();
		
		int c= add(a,b);
		System.out.println(c);
		sc.close();
	}
}