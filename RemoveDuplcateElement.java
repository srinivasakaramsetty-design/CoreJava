package base;

public class RemoveDuplcateElement 
{

	public static void main(String[] args) 
	{
		
		int arr[] = {1,2,2,3,4,4,5};

		for(int i = 0; i < arr.length; i++)
		{
			int j;

			for(j = 0; j < i; j++)   // 0 < 0
			{
				if(arr[i] == arr[j])  // 1 == 1
				{
					break;
				}
			}

			if(i == j) // 0 == 0
			{
				System.out.println(arr[i]);
			}
		}
		
		
		
	}

}
