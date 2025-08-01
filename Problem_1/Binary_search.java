//java
public class Binary_search {
	
	public static int binary_search(int []arr, int target) {
		int low = 0;
		int high = arr.length - 1;
		while(low<=high)
		{
			int mid = (low + high)/2;
			
			if(arr[mid] == target) // target is found then return the index of target that is mid
			{
				return mid;
			}
			
			if(arr[mid]<target) // if target is greater than arr[mid] then search on right side of mid
			{
				low = mid +1; 
			
			}
			else // else search on the left side of mid
			{
				high = mid - 1;
			}
		}
		return -1; //if target not found return -1
	}

	public static void main(String[] args) {
		
		
		//test case 1
		int arr[] = {-1,0,3,5,9,12};
		int target = 9;
		int ans = binary_search(arr,target);
		System.out.println("Output for test case 1: "+ans); //expected 4
		
		// test case 2
		int target_2 = 10;
		int ans_test_2 = binary_search(arr,target_2);
		System.out.println("Output for test case 2: " + ans_test_2); //expected -1
		
		//test case 3
		int arr_2[] = {2};
		int target_3 = 2;
		int ans_test_3 = binary_search(arr_2,target_3);
		System.out.println("Output for test case 3: " + ans_test_3); //expected 0
		
		
				

	}

}
