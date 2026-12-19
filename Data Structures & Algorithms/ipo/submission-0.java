class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        PriorityQueue<Project> minPq = new PriorityQueue<>();
        int n = capital.length;
        for(int i=0;i<n;i++){
            minPq.offer(new Project(profits[i],capital[i]));
        }
        PriorityQueue<Integer> maxPq = new PriorityQueue<>(Comparator.reverseOrder());
        while(k>0){
            while(!minPq.isEmpty() && minPq.peek().capital<=w){
                maxPq.offer(minPq.poll().profit);
            }
            if(maxPq.isEmpty()) break;
            w+=maxPq.poll();
            k--;
        }
        return w;
    }
    class Project implements Comparable<Project>{
        int profit;
        int capital;
        Project(int profit,int capital){
            this.profit=profit;
            this.capital=capital;
        }
        public int compareTo(Project p){
            return this.capital-p.capital;
        }
    }
}