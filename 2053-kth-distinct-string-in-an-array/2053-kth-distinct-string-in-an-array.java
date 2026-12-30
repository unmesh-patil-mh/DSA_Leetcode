class Solution {
	public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new LinkedHashMap<>();

        for(int i = 0 ; i < arr.length ; i++){
            map.put(arr[i] , map.getOrDefault(arr[i], 0) + 1);
        }
        
        String[] result = new String[arr.length];
        
        int j = 0;
        for(Map.Entry<String,Integer> entry : map.entrySet()) {
        	if(entry.getValue() == 1){
                result[j++] = entry.getKey();
            };
        }
        System.out.println(Arrays.toString(result));
        if(j < k) {
        	return "";
        }
        
        return result[k - 1];
    }
}