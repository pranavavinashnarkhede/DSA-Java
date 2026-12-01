import java.util.*;

class SlidingWindowMaximum
{
    public static void main(String A[])
    {
        int nums[] = {1,3,-1,-3,5,3,6,7};
        int k = 3 ;

        int left = 0 ;

        int result[] = new int[nums.length - k + 1];
        int index = 0 ;

        // ArrayDeque to store maximum of current window
        Deque<Integer> maximum = new ArrayDeque<> ();

        for(int right = 0 ; right < nums.length ; right++)
        {
            while(!maximum.isEmpty() && nums[maximum.peekLast()] < nums[right] )
            {
                maximum.pollLast();
            }

            maximum.offerLast(right);

            while(right - left + 1 > k)
            {
                left++;
                
                if(maximum.peekFirst() < left)
                {
                    maximum.pollFirst();
                }
            }

            if(right - left + 1  == k)
            {
                result[index] = nums[maximum.peekFirst()];
                index++;
            }
            
        }

        for(Integer no : result)
        {
            System.out.print(no + "\t");
        }

    }
}


/*
--------------------------------------------------------------------
Problem Name : Sliding Window Maximum
LeetCode     : #239

Approach:
Use Sliding Window and Monotonic Deque to find the maximum
element in every window of size k.

- Create a Deque to store array indices.
- Traverse the array using the right pointer.
- Remove indices from the back whose values are smaller than
  the current element.
- Add the current index to the Deque.
- If the window size exceeds k, move the left pointer forward.
- Remove the front index if it is outside the current window.
- When the window size becomes k, add the front element's value
  to the result array.
- Return the result containing maximum elements of each window.

Complexity:
Time  : O(n)
Space : O(k)

--------------------------------------------------------------------
*/