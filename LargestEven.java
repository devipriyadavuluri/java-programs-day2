package presentation_class_day2;

import java.util.Scanner;

public class LargestEven {
	public static int[] sortArray(int[] arr)
	{
		for(int i=0; i<arr.length; i++)
		{
			for(int j=0; j<i; j++)
			{
				if(arr[i]>arr[j])
				{
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		return arr;
	}
	public static int evenElement(int [] arr)
	{
		int sort[]=sortArray(arr);
		int val=0;
		for(int i=0; i<sort.length;i++)
		{
			if(sort[i]%2==0)
			 val=sort[i];
			break;
		}
		return val;
	}
	public static void printArray(int[] arr)
	{
		for(int i=0; i<arr.length; i++)
		{
			System.out.print(arr[i]+" ");
		}
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("enter number of elements"+size+"array");
		for(int i=0; i<arr.length; i++)
		{
			arr[i]=sc.nextInt();
		}
		int sort[]=sortArray(arr);
		printArray(sort);
		System.out.println("largest even element is:");
		System.out.println(evenElement(sort));
		
	}
}
