package base;

public class missingnumber
{

	public static void main(String[] args)
	{
		int arr[] = {1,2,3,5};

		int n = 5;

		int sum = n * (n + 1) / 2;
		
		// sum = 5 * 5+1 /2 => 15 

		int arraySum = 0;

		for(int i = 0; i < arr.length; i++)
		{
			arraySum = arraySum + arr[i]; // 0 + 1 => 1 
		}

		int missingNumber = sum - arraySum; // 15 - 11 => 4

		System.out.println(missingNumber); // 4 
		
		
	}

}
