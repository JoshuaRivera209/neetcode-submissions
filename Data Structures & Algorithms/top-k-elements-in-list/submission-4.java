class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        /*
            we want to build a frequency array and then put together a sorted list of numbers based on frequency
            
            we can do this by first building the frequency array and then applying bucket sort to this

            the frequency list will be organized such that a hashmap is used to indicate number (key) and frequency (value).

            once the hashmap is built, we will iterate through the hashmap, using the key to index the number and we will place this number into the frequency array
            where freq[i] == value

            once bucket sort is applied we should have a list of lists, where the frequency is the index and the value is a list
            containing the values from nums that occur at that frequency.

            then, we iterate through the frequency array *backwards* to ensure we get the k most elements. we iterate k times, simply adding the values we come
            across to our result array and then return said array.

            time complexity: O(n)
            space complexity: O(n)

            steps to completion:
            - create hashmap
            - create frequency array
            - create result array
            - iterate through nums and build out frequency hashmap
            - iterate through hashmap and run bucket sort, placing numbers into frequency array
            - iterate through freq array backwards k times, adding numbers until the output array is filled

            bounds:
            -> 1 <= nums.length <= 10^4
            -> -1000 <= nums[i] <= 1000
            -> 1 <= k <= number of distinct elements in nums
            -> max size of freq array is nums.length, assuming nums is filled with the same number ex: [1,1,1,1,1,1,1,1]
        */


        HashMap<Integer, Integer> freqMap = new HashMap<>();
        List<Integer>[] freqArr = new List[nums.length+1];
        int[] res = new int[k];
        int count = 0;

        // initialize freqArr
        Arrays.setAll(freqArr, i -> new ArrayList<>());

        for (int n : nums) {
            freqMap.put(n, freqMap.getOrDefault(n, 0)+1);
        }
        freqMap.forEach((key, value) -> {
            freqArr[value].add(key);
        });
        for (int i=freqArr.length-1; i>0 && count < k; i--) {
            for (int n : freqArr[i]) {
                res[count++] = n;
            }
        }
        return res;
    }
}
