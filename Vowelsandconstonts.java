package base;

public class Vowelsandconstonts {

	public static void main(String[] args) 
	{
		
		String name = "Playwright";
		
		int vcount = 0;
		
		int ccount = 0;
		
		for (int i = 0; i < name.length(); i++)
		{
			char ch = name.charAt(i);

			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
					|| ch == 'O' || ch == 'U') {
				vcount++;
			} else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
				ccount++;
			}
		}
		
		System.out.println("Number of Vowels: " + vcount);
		System.out.println("Number of Consonants: " + ccount);

	}

}
