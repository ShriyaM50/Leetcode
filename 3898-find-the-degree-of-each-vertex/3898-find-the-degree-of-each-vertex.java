class Solution {
    public int[] findDegrees(int[][] matrix) {
        ArrayList<Integer>list=new ArrayList<>();
        int r=matrix.length;
        
       
        int[] ans=new int[r];
        for(int i=0;i<r;i++){
            int count=0;
            for(int j=0;j<r;j++){
            if(matrix[i][j]==1){
                count++;
            }
            }
            ans[i]=count;
        }
        return ans;
    }
}