class Solution {
    public int[] twoSum(int[] numbers, int target) {
        /*
            the big thing to use to our advantage for this problem is the fact that the array is sorted in non-decreasing order.

            this arguably makes this problem easier than the original two sum problem.

            how we can use this to our advantage is utilizing a 2 pointer (left, right) method and narrowing down our sum based on our pointer position
            
            we know that the left will have lower values than the right, so we can simply adjust our pointer position in order to find our target sum.

            steps to completion:
            - start pointers on left and right ends of the array
            - set up a while loop that exits when l>=r AKA, the condition inside will be while (l<r)
            - take the sum of them and compare it to the target
            - if sum < target, we need the sum to get bigger -> move left pointer forward
            - if sum > target, we need the sum to get smaller -> move right pointer back
            - repeat this until target is found
            - we know there is exactly 1 valid solution, so there is no worry about not finding it or having the wrong pair
            - return int[] containing the 2 values
        */

        int l = 0;
        int r = numbers.length-1;
        while (l<r) {
            int sum = numbers[l] + numbers[r];
            if (sum < target) {
                l++;
            } else if (sum > target) {
                r--;
            } else {
                return new int[] {l+1, r+1};
            }
        }
        return new int[] {0,0};
    }
}
