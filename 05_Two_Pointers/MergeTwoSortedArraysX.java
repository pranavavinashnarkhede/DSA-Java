class MergeTwoSortedArraysX
{
    public static void main(String A[])
    {
        int arr1[] = {1, 4, 8, 10} ;
        int arr2[] = {2, 3, 9} ;

        int result[] = new int[arr1.length + arr2.length] ;

        int index1 = 0 , index2 = 0 , result_index = 0 ;

        while(index1 < arr1.length && index2 < arr2.length)
        {
            if(arr1[index1] < arr2[index2])
            {
                result[result_index] = arr1[index1];
                index1++;
                result_index++;
            }
            else   // (arr1[index1] == arr2[index2] || arr2[index2] < arr1[index1])
            {
                result[result_index] = arr2[index2];
                index2++;
                result_index++;
            }
        }

        while(index1 < arr1.length)
        {
            result[result_index] = arr1[index1];
            result_index++;
            index1++;
        }

        while(index2 < arr2.length)
        {
            result[result_index] = arr2[index2];
            result_index++;
            index2++;
        }

        for(Integer no : result)
        {
            System.out.print(no+"\t");
        }

    }
}

/*
--------------------------------------------------------------------
Problem Name : Merge Two Sorted Arrays

Problem:
Given two sorted arrays, merge them into one sorted array while
preserving the order of elements and duplicate values.

Approach:
Use two pointers, one for each array.

- Compare the elements pointed to by both pointers.
- Add the smaller element to the result array and move that pointer.
- After one array is exhausted, copy the remaining elements from
  the other array.

Complexity:
Time  : O(n + m)
Space : O(n + m)
--------------------------------------------------------------------
*/