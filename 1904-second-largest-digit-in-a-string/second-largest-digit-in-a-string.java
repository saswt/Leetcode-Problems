class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<> (Collections.reverseOrder());
        Set<Integer> seen = new HashSet<>();

        for(char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int num = ch - '0';

                if(!seen.contains(num)) {
                    maxHeap.offer(num);
                    seen.add(num);
                }
            }
        }
        maxHeap.poll();

        if(maxHeap.size() >= 1) {
            return maxHeap.peek();
        }
        return -1;
    }
}