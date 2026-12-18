class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;

        // Store enqueue time, processing time, original index
        int[][] arr = new int[n][3];

        for (int i = 0; i < n; i++) {
            arr[i] = new int[]{tasks[i][0], tasks[i][1], i};
        }

        // Sort by enqueue time
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        // Min heap: processing time, then original index
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[2], b[2]);
        });

        int[] result = new int[n];
        int index = 0;
        int resIndex = 0;
        long currentTime = 0;

        while (index < n || !pq.isEmpty()) {

            // If CPU is idle, jump to next task's enqueue time
            if (pq.isEmpty() && index < n) {
                currentTime = Math.max(currentTime, arr[index][0]);
            }

            // Add all tasks that have arrived
            while (index < n && arr[index][0] <= currentTime) {
                pq.offer(arr[index]);
                index++;
            }

            // Execute shortest available task
            int[] task = pq.poll();

            result[resIndex++] = task[2];

            currentTime += task[1];
        }

        return result;
    }
}