class SubarrayProductLessThanK
{
    public static void main(String A[])
    {
        int nums[] = {10,5,2,6};
        int k = 100 ;
        int left = 0 , right = 0 ;
        int windowProduct = 1 ;
        int iCount = 0 ;

        if(k <= 1)
        {
            return 0;
        }

        for(right = 0 ; right < nums.length ; right++)
        {
            windowProduct = windowProduct * nums[right];

            while(windowProduct >= k)
            {
                windowProduct = windowProduct / nums[left];
                left++;
            }

            // here window always valid so we count all the valid subarrays
            iCount = iCount + (right - left + 1);
            
        }

        System.out.println(iCount);
    }
}

/*
--------------------------------------------------------------------
Problem Name : Subarray Product Less Than K
LeetCode     : #713

Approach:
Use Sliding Window to count contiguous subarrays whose product
is strictly less than k.

- Initialize left = 0 and windowProduct = 1.
- If k <= 1, return 0 because all array elements are positive.
- Traverse the array using the right pointer.
- Multiply the current element with windowProduct.
- If windowProduct >= k, shrink the window by dividing
  the leftmost element and moving left forward.
- Once the window becomes valid, add (right - left + 1)
  to the count.
- Repeat until the entire array is traversed.
- Return the total count.

Complexity:
Time  : O(n)
Space : O(1)

--------------------------------------------------------------------
*/