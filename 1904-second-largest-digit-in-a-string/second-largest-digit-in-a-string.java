class Solution {
    public int secondHighest(String s) {
        return solve(s);
    }
    public int solve(String s){
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num=ch-'0';
                map.put(num,map.getOrDefault(ch,0)+1);
            }
        }
        PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());
        pq.addAll(map.keySet());
       
        if(pq.size()>=2){
            pq.poll();
            return pq.poll();
        }
        return -1;
    }
}