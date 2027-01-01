// 739. Daily Temperatures
// Difficulty: Medium
// URL: https://leetcode.com/problems/daily-temperatures/
//
// Given an array of integers temperatures represents the daily temperatures, return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature. If there is no future day for which this is possible, keep answer[i] == 0 instead.
//
//
//
// Example 1:
//
// Input: temperatures = [73,74,75,71,69,72,76,73]
// Output: [1,1,4,2,1,1,0,0]
// Example 2:
//
// Input: temperatures = [30,40,50,60]
// Output: [1,1,1,0]
// Example 3:
//
// Input: temperatures = [30,60,90]
// Output: [1,1,0]
//
//
//
// Constraints:
//
// 	  * 1 <= temperatures.length <= 105
//
// 	  * 30 <= temperatures[i] <= 100

//arrays arraylist arraydeque priorty queues hashmap, hashset treemap treeset

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int maxVal = 0;

        for(int i : temperatures) maxVal = Math.max(maxVal, i);

        //hashmap for value-index storage

        HashMap<Integer, List<Integer>> map = new HashMap<>();

        for(int i = 0;i<n;i++){
            int val = temperatures[i];

            if(map.containsKey(val)){
                map.get(val).add(i);
            } else{
                map.put(val, new ArrayList<Integer>());
                map.get(val).add(i);
            }
        }

        //binary search to find which value is best closest to the ith value

        int[] result = new int[n];

        for(int i = 0;i<n;i++){
            int ans = -1;
            
            for(int s = temperatures[i]+1;s<=maxVal;s++){
                boolean found = false;
                
                if(map.containsKey(s)){
                    for(int index: map.get(s)){
                        if(index > i) {
                            ans = index;
                            found = true;
                            break;
                        }
                    }
                }
                
                if(found){
                    break;
                }
            }

            if(ans != -1) {
                result[i] = ans-i;
            }
        }

        return result;
    }
}