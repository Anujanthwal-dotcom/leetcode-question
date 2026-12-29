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

        for(int num: nums) set.add(num);

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0;i<nums.length;i++){
            int num = nums[i];

            if(set.contains(num-1)) {
                map.put(num, num-1);
            }
            
            if(set.contains(num+1)){
                map.put(num, num+1);
            }
        }

        int maxLen = nums.length == 0 ? 0: 1;

        HashSet<Integer> s = new HashSet<>();
        
        for(int key: map.keySet()){
            if(s.contains(key)) continue;
            else s.clear();
            s.add(key);
            int value = map.get(key);
            s.add(value);
            System.out.println(key+" "+value);

            while(map.containsKey(value) && !s.contains(map.get(value))){
                value = map.get(value);
                s.add(value);
            }

            maxLen = Math.max(maxLen, s.size());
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