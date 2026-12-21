// Last updated: 12/21/2026, 1:41:41 PM
1class Solution {
2    public int[][] transpose(int[][] matrix) {
3        int arr[][]=new int[matrix[0].length][matrix.length];
4        for(int i=0;i<matrix[0].length;i++){
5            for(int j=0;j<matrix.length;j++){
6                arr[i][j]=matrix[j][i];
7            }  
8        }
9        return arr;
10    }
11}