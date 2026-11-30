import java.util.*;

class NumberOfSubstringsContainingAllThreeCharacters
{
    public static void main(String A[])
    {
        String s = "aaacb";
        int left = 0 ;
        int matched = 0 ;
        int count = 0 ;
        char ch = '\0';


        HashMap <Character , Integer> map = new HashMap <> ();

        for(int right = 0 ; right < s.length() ; right++)
        {
            ch = s.charAt(right);

            if(!map.containsKey(ch))
            {
                matched++;
            }

            map.put(ch , map.getOrDefault(ch , 0) + 1);

            while(matched == 3)
            {
                int temp = s.length() - right ;
                count = count + temp ;

                ch = s.charAt(left);

                map.put(ch , map.getOrDefault(ch , 0) - 1);

                if(map.get(ch) == 0)
                {
                    map.remove(ch);
                    matched--;
                }

                left++;
            }

        }

        System.out.println(count);

    }
}

/*
--------------------------------------------------------------------
Problem Name : Number of Substrings Containing All Three Characters
LeetCode     : #1358

Approach:
Use Sliding Window and HashMap to count valid substrings.

- Initialize left = 0 and count = 0.
- Use a HashMap to store character frequencies.
- Traverse the string using the right pointer.
- Track the number of distinct characters using matched.
- When matched == 3, all three characters are present.
- Add s.length() - right to count because all extensions
  of the current window are also valid substrings.
- Shrink the window by moving the left pointer.
- Update character frequencies and matched accordingly.
- Repeat until the entire string is traversed.

Complexity:
Time  : O(n)
Space : O(1)

--------------------------------------------------------------------
*/