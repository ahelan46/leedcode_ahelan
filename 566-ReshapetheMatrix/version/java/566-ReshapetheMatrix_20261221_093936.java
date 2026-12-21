// Last updated: 12/21/2026, 9:39:36 AM
1class Solution {
2    public int[][] matrixReshape(int[][] mat, int r, int c) {
3        int ro=mat.length;
4        int co=mat[0].length;
5        if((ro*co)!=(r*c)){
6            return mat;
7        }
8        int rp[][]=new int[r][c];
9        int or=0;
10        int oc=0;
11        for(int i=0;i<ro;i++){
12            for(int j=0;j<co;j++){
13                if(oc==c){
14                    or++;
15                    oc=0;
16                }
17                rp[or][oc]=mat[i][j];
18                oc++;
19
20            }
21
22        }
23        return rp;
24    }
25}
26