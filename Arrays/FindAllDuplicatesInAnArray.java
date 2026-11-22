import java.util.*;

class Solution {
    public List<Integer> findDuplicates(int[] nums) 
    {
        List<Integer> result = new ArrayList<> ();

        for(int i = 0 ; i < nums.length ; i++)
        {
            int index = Math.abs(nums[i]) - 1 ;

            if(nums[i] < 0)
            {
                result.add(index + 1);
            }
            else
            {
                nums[index] = -nums[index];
            }

        }

        return result ;
    }
}

/*
--------------------------------------------------------------------
Problem Name : Find All Duplicates in an Array
LeetCode     : #442

Problem:
Given an integer array nums of length n, where each element
appears once or twice and contains values between 1 and n,
return all elements that appear twice.

Approach:
Use Array Index Marking to identify duplicate elements without
using an additional frequency array or HashMap.

- Create an ArrayList to store the duplicate elements.
- Traverse the input array.
- Calculate the index using Math.abs(nums[i]) - 1.
- Use the absolute value because some array elements may
  already be marked as negative.
- Check the value at the calculated index.
- If the value is negative, it means the corresponding number
  has already been visited.
- Add index + 1 to the result list because array indexing
  starts from 0, while the numbers start from 1.
- Otherwise, mark the element at that index as negative.
- Continue until all elements are processed.
- Return the list containing all duplicate elements.

The sign of each array element is used as a marker to identify
whether a number has already been visited.

Complexity:
Time  : O(n), because every array element is visited once.
Space : O(1) auxiliary space, excluding the result list.

Note:
The original input array is modified during the process.

--------------------------------------------------------------------
*/