package base;

public class Removeduplicate
{

	public static void main(String[] args)
	{
		String str = "java";
		
		// withoutf using string builder 
		
		String result = "";
		
		for (int i = 0; i < str.length(); i++) 
		{
			char ch = str.charAt(i);
			
			if (result.indexOf(ch) == -1) 
			{
				result = result + ch;
			}
		}
		
		System.out.println(result);
		
	}

}
