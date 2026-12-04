class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int count = 0;
        int i=0;
        int j=people.length-1;
        Arrays.sort(people);
        while(i<=j){
            if(people[j]==limit){
                count++;
                j--;
            }else if(people[j]<limit){
                if(people[j]+people[i]==limit || people[j]+people[i]<limit){
                    count++;
                    i++;
                    j--;
                }else if(people[j]+people[i]>limit){
                    count++;
                    j--;
                }
            }
        }
        return count;
    }
}