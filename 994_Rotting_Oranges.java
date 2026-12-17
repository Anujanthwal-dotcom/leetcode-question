// 994. Rotting Oranges
// Difficulty: Medium
// URL: https://leetcode.com/problems/rotting-oranges/
//
// You are given an m x n grid where each cell can have one of three values:
//
// 	  * 0 representing an empty cell,
//
// 	  * 1 representing a fresh orange, or
//
// 	  * 2 representing a rotten orange.
//
// Every minute, any fresh orange that is 4-directionally adjacent to a rotten orange becomes rotten.
//
// Return the minimum number of minutes that must elapse until no cell has a fresh orange. If this is impossible, return -1.
//
//
//
// Example 1:
//
// Input: grid = [[2,1,1],[1,1,0],[0,1,1]]
// Output: 4
//
// Example 2:
//
// Input: grid = [[2,1,1],[0,1,1],[1,0,1]]
// Output: -1
// Explanation: The orange in the bottom left corner (row 2, column 0) is never rotten, because rotting only happens 4-directionally.
//
// Example 3:
//
// Input: grid = [[0,2]]
// Output: 0
// Explanation: Since there are already no fresh oranges at minute 0, the answer is just 0.
//
//
//
// Constraints:
//
// 	  * m == grid.length
//
// 	  * n == grid[i].length
//
// 	  * 1 <= m, n <= 10
//
// 	  * grid[i][j] is 0, 1, or 2.

class Solution {

    public int orangesRotting(int[][] grid) {
        int[][] dir = {
            {0,1}, {1,0},{-1,0},{0,-1}
        };
        
        int m = grid.length;
        int n = grid[0].length;

        ArrayDeque<int[]> q = new ArrayDeque<>();

        int fresh = 0;
        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                if(grid[i][j] == 2){
                    q.addLast(new int[]{i,j});
                } else if(grid[i][j] == 1) {
                    fresh++;
                }
            }
        } 

        int minutes = 0;
        int made = 0;
        while(!q.isEmpty()){
            int size = q.size();

            while(size-->0){
                int[] top = q.pollFirst();
                int x = top[0];
                int y = top[1];

                for(int[] d: dir){
                    int nx = x + d[0];
                    int ny = y + d[1];

                    if(nx>=0 && nx<m && ny>=0 && ny<n && grid[nx][ny] == 1){
                        made++;
                        grid[nx][ny] = 2;
                        q.addLast(new int[]{nx,ny});
                    }
                }
            }
            minutes++;
        }

        if(made != fresh){
            return -1;
        }

        return minutes == 0? minutes : minutes-1;
    }
}