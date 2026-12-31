class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        }

        List<String> li=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(hm.get(arr[i])==1){
                li.add(arr[i]);
            }
        }

        if(k-1 < li.size()){
            return li.get(k-1);
        }

        return "";


    }
}