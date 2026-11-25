class SumOfSquareNumbers {
    public static void main(String A[]) 
    {
        // input
        int c = 5 ;

        long left = 0 ;
        long right =(int) Math.sqrt(c);
        long sum = 0 ;
        boolean flag = false;
        
        // if c is 0 then return true because 0 * 2 + 0 * 2 = 0
        if(c == 0)
        {
            flag = true;

        }
        else
        {
            while(left <= right)
            {
                sum = left * left + right * right ;
                if(sum == c)
                {
                    flag = true ;
                    break;
                }
                else if(sum > c)
                {
                    right--;
                }
                else
                {
                    left++;
                }
            }
        }

        System.out.println(flag);
    }
}

/*
--------------------------------------------------------------------
Problem Name : Sum of Square Numbers
LeetCode     : #633

Problem:
Given a non-negative integer c, determine whether there exist two
integers a and b such that:

    a² + b² = c

Return true if such integers exist; otherwise, return false.

Approach:
Use the Two Pointers technique.

- Initialize left to 0 and right to sqrt(c).
- Calculate the sum of their squares.
- If the sum equals c, a valid pair is found.
- If the sum exceeds c, decrement right.
- If the sum is less than c, increment left.
- Continue until the pointers cross.
- If c is 0, return true because 0² + 0² = 0.

Use long variables to avoid integer overflow when calculating
the sum of squares.

Complexity:
Time  : O(√c)
Space : O(1)
--------------------------------------------------------------------
*/