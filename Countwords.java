/*Q5 : Write a Java program to count the number of words in a text file.
Concept Focus: File reading + String operations
Explanation:
 This question combines reading from a file and basic string manipulation to count words.
*/

import java.io.*;
public class Countwords
{
	public static void main(String [] args)throws Exception
	{
		FileReader fin = new FileReader("D:\\May-2025\\Q1\\abc.txt");
		BufferedReader br=new BufferedReader(fin);
		String data;
		int count=0;
		while((data=br.readLine())!=null)
		{ String[] str=data.split("\\s+");
			count+=str.length;
		}
		System.out.println("No of words is : "+count);
	}
}