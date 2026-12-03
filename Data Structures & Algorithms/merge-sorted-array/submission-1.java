class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        while(m-1>=0 && n-1>=0){
            if(nums1[m-1]>nums2[n-1]){
                nums1[m+n-1] = nums1[m-1];
                m--;
            }else if(nums1[m-1]<nums2[n-1]){
                nums1[m+n-1] = nums2[n-1];
                n--;
            }else{
                nums1[m+n-1] = nums1[m-1];
                m--;
                nums1[m+n-1] = nums2[n-1];
                n--;
            }
        }
        while(n-1>=0){
            nums1[m+n-1] = nums2[n-1];
            n--;
        }
    }
}