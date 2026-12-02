class Solution {
    public int[] sortArray(int[] nums) {
        return sortArray(nums,0,nums.length-1);
    }
    public int[] sortArray(int[] nums , int l ,int r) {
        if(l==r) return new int[]{nums[l]};
        int mid = l + (r-l)/2;
        int leftArr[] = sortArray(nums,l,mid);
        int rightArr[] = sortArray(nums,mid+1,r);
        return merge(leftArr,rightArr);
    }
    public int[] merge(int[] leftArr,int[] rightArr){
        int[] result = new int[leftArr.length+rightArr.length];
        int i = 0;
        int j = 0;
        int index = 0;
        while(i<leftArr.length && j<rightArr.length){
            if(leftArr[i]<rightArr[j]){
                result[index++] = leftArr[i];
                i++;
            }else if(leftArr[i]>rightArr[j]){
                result[index++] = rightArr[j];
                j++;
            }else{
                result[index++] = leftArr[i];
                i++;
                result[index++] = rightArr[j];
                j++;
            }
        }
        while(i<leftArr.length){
            result[index++] = leftArr[i];
            i++;
        }
        while(j<rightArr.length){
            result[index++] = rightArr[j];
            j++;
        }
        return result;
    }
}