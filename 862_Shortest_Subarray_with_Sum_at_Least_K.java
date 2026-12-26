// 862. Shortest Subarray with Sum at Least K
// Difficulty: Hard
// URL: https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/
//
// Given an integer array nums and an integer k, return the length of the shortest non-empty subarray of nums with a sum of at least k. If there is no such subarray, return -1.
//
// A subarray is a contiguous part of an array.
//
//
//
// Example 1:
//
// Input: nums = [1], k = 1
// Output: 1
// Example 2:
//
// Input: nums = [1,2], k = 4
// Output: -1
// Example 3:
//
// Input: nums = [2,-1,2], k = 3
// Output: 3
//
//
//
// Constraints:
//
// 	  * 1 <= nums.length <= 105
//
// 	  * -105 <= nums[i] <= 105
//
// 	  * 1 <= k <= 109

class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] sum = new long[n];
        
        sum[0] = nums[0];
        for(int i = 1;i<n;i++) sum[i] = sum[i-1]+nums[i];

        //sum with their maximum length
        TreeMap<Long, Integer> map = new TreeMap<>();
        map.put(0l,0);
        int smallest = Integer.MAX_VALUE;

        for(int i = 0;i<n;i++){
            long com = sum[i] - (long)k;
            int mxLen = -1;
            
            //find the sums <= com and max length....
            for(var entry: map.headMap(com, true).entrySet()){
                mxLen = Math.max(mxLen, entry.getValue());
            }
            if(mxLen != -1)
                smallest = Math.min(i+1 - mxLen, smallest);
            map.put( sum[i], i+1);
        }

        return smallest == Integer.MAX_VALUE ? -1 : smallest;
    }
}