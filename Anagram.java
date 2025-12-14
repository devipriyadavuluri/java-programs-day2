package presentation_class_day2;

import java.util.Scanner;

public class Anagram {
	public static boolean stringLength(String str1,String str2)
	{
		char ch1[]=str1.toCharArray();
		char ch2[]=str2.toCharArray();
		if(ch1.length==ch2.length)
		{
			return true;
		}
		return false;
	}
	public static boolean StringChar(String str1,String str2)
	{
		char[] ch1=str1.toCharArray();
		char []ch2=str2.toCharArray();
		boolean status=true;
		if(!stringLength(str1,str2))
		{
			return status=false;
		}
		else
		{
			for(int i=0; i<ch1.length; i++)
			{
				if(ch1[i]!=ch2[i] && ch1[i]!=ch2[i]+32 && ch1[i]+32!=ch2[i])
					return status=false;
				    break;
			}
		}
		return status;
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter string1");
		String str=sc.next();
		System.out.println("enter str2");
		String str2=sc.next();
		boolean checkString=StringChar(str,str2);
		System.out.println(checkString);
	}

}
