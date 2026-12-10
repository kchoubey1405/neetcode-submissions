class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int left = 0;
        int right = m-1;
        int mid = -1;
        while(left<=right){
            mid = left + (right-left)/2;
            if(matrix[mid][n-1]==target) return true;
            if(matrix[mid][n-1]>target){
                if(matrix[mid][0]==target) return true;
                if(matrix[mid][0]<target){
                    int l =0;
                    int r = n-1;
                    while(l<=r){
                        int middle = l + (r-l)/2;
                        if(matrix[mid][middle]==target) return true;
                        if(matrix[mid][middle]<target){
                            l = middle+1;
                        }else{
                            r=middle-1;
                        }
                    }
                    return false;
                }else{
                    right = mid-1;
                }
            }else{
                left = mid+1;
            }
        }
        return false;
    }
}
