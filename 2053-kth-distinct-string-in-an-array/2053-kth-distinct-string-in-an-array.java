class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        HashMap<Integer,String> ans = new HashMap<>();
        int a=1;
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1){
                ans.put(a++,arr[i]);
            }
        }
        if(ans.containsKey(k)){
            return ans.get(k);
        }
        return "";
    }
}