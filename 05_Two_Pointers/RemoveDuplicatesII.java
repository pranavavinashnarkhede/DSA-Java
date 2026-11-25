class RemoveDuplicatesII
{
    public static void main(String A[])
    {
        int arr[] = {1, 1, 1, 2, 2, 3};
        
        int scan = 0 , write = 0 ;

        while(scan != arr.length)
        {
            if(write < 2 || arr[scan] != arr[write-2])
            {
                arr[write] = arr[scan];
                write++;
            }
            scan++;
        }

        System.out.println("Number of valid elements : " + write);

        System.out.print("Valid elements : ");

        for(int i = 0 ; i < write ; i++)
        {
            System.out.print(arr[i]+"\t");
        }
    }
}

/*
--------------------------------------------------------------------
Problem Name : Remove Duplicates II

Problem:
Given a sorted array, remove duplicates in-place so that each
element appears at most twice.

Approach:
Use two pointers: scan and write.

- scan traverses the original array.
- write represents the position where the next valid element
  should be placed.
- Allow the first two occurrences of every value.
- For subsequent occurrences, compare the current element with
  arr[write - 2].
- If they are different, the current element can be included.

Complexity:
Time  : O(n)
Space : O(1)
--------------------------------------------------------------------
*/