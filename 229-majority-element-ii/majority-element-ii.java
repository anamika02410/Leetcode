class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer>ll=new ArrayList<>();
        return solve(nums,ll);
    }
    public List<Integer> solve(int[]nums,List<Integer>ll){
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],1);
            }
        }
        for(int key:map.keySet()){
            if(map.get(key)>n/3){
                ll.add(key);
               
            }
        }
        return ll;

    }
}