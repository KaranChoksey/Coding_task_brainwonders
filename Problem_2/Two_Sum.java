
public class Two_Sum {
	
	public static int[] two_sum(int[] nums, int target)
	{
		for(int i=0;i<nums.length;i++) //comparing the elements with  each other
		{
			for(int j = i+1;j<nums.length;j++)
			{
				if(nums[i]+nums[j] == target) // target found then return the indexes
				{
					return new int[] {i,j};
				}
			}
		}
		return new int[]{}; // return empty array if index not found
	}
	
	public static void print_result(int[] result) {
        if (result.length == 2) {
            System.out.println("[" + result[0] + ", " + result[1] + "]");
        } else {
            System.out.println("No valid pair found");
        }
    }

	public static void main(String[] args) {
		
		
		int[] nums1 = {2, 7, 11, 15};
        int target1 = 9;
        int[] result1 = two_sum(nums1, target1);
        System.out.print("Output for Test Case 1: "); // expected output [0,1]
        print_result(result1);

        // Test Case 2
        
        int target2 = 6;
        int[] result2 = two_sum(nums1, target2);
        System.out.print("Output for Test Case 2: ");// expected output No valid pair found
        print_result(result2);

        // Test Case 3
        int[] nums2 = {3, 3};
        int target3 = 6;
        int[] result3 = two_sum(nums2, target3);
        System.out.print("Output for Test Case 3: "); // expected output [0,1]
        print_result(result3);

	}

}
