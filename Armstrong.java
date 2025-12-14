package presentation_class_day2;

import java.util.Scanner;

public class Armstrong {
	public static int countDigit(int n)
	{
		int count=0;
		while(n!=0)
		{
			count++;
			n=n/10;
		}
		return count;
	}
	public static int Exponent(int base,int power)
	{
		int res=1;
		for(int i=1; i<=power; i++)
		{
			res=res*base;
		}
		return res;
	}
	public static boolean checkArmstrong(int n)
	{
		int temp=n;
		int power=countDigit(temp);
		int sum=0;
		while(n!=0)
		{
			int rem=n%10;
			sum=sum+Exponent(rem,power);
			n=n/10;
		}
		if(sum==temp)
		{
			return true;
		}
		return false;
				
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int n=sc.nextInt();
		boolean checkArmstrong=checkArmstrong(n);
		System.out.println(checkArmstrong);
	}

}
