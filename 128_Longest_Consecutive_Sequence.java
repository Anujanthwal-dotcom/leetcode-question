// 128. Longest Consecutive Sequence
// Difficulty: Medium
// URL: https://leetcode.com/problems/longest-consecutive-sequence/
//
// Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.
//
// You must write an algorithm that runs in O(n) time.
//
//
//
// Example 1:
//
// Input: nums = [100,4,200,1,3,2]
// Output: 4
// Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.
//
// Example 2:
//
// Input: nums = [0,3,7,2,5,8,4,6,0,1]
// Output: 9
//
// Example 3:
//
// Input: nums = [1,0,1,2]
// Output: 3
//
//
//
// Constraints:
//
// 	  * 0 <= nums.length <= 105
//
// 	  * -109 <= nums[i] <= 109

class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int n: nums) set.add(n);
        int maxLen = 0;
        
        HashSet<Integer> con = new HashSet<>();

        for(int v: set){
            if(con.contains(v)) continue;
            int t = v;
            int mx = 1;
            con.add(t);
            while(set.contains(t+1)){
                mx++;
                t++;
                con.add(t);
            }

            maxLen = Math.max(maxLen, mx);
        }
        return maxLen;
    }
}


/**
if we use priority queue -> log n

if we set then n

if we use sorting the nlogn

set:
store all the numbers

for x, check x-1 and x+1 -> present then 

or use hashmap + set

x -> x+1 or x-1 if present 

then loop them to find the longest chain....
 */