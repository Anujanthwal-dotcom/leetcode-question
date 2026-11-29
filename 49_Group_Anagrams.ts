// 49. Group Anagrams
// Difficulty: Medium
// URL: https://leetcode.com/problems/group-anagrams/
//
// Given an array of strings strs, group the anagrams together. You can return the answer in any order.
//
//
//
// Example 1:
//
// Input: strs = ["eat","tea","tan","ate","nat","bat"]
//
// Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
//
// Explanation:
//
// 	  * There is no string in strs that can be rearranged to form "bat".
//
// 	  * The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
//
// 	  * The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.
//
// Example 2:
//
// Input: strs = [""]
//
// Output: [[""]]
//
// Example 3:
//
// Input: strs = ["a"]
//
// Output: [["a"]]
//
//
//
// Constraints:
//
// 	  * 1 <= strs.length <= 104
//
// 	  * 0 <= strs[i].length <= 100
//
// 	  * strs[i] consists of lowercase English letters.

function groupAnagrams(strs: string[]): string[][] {
    let ans: string[][] = [];
    let map: Map<string, string[]> = new Map();

    for (let s of strs) {
        //frequency count
        let fr: number[] = Array.from({ length: 26 }, () => 0);

        for (let c of s) {
            fr[c.charCodeAt(0) - 'a'.charCodeAt(0)]++;
        }
        let key: string = fr.reduce((k, c) => k +'-'+ String(c), '');

        let val = map.get(key) ?? ([] as string[]);
        val.push(s);
        map.set(key, val);
    }

    for (let [key, value] of map) {
        ans.push(value);
    }

    return ans;
};