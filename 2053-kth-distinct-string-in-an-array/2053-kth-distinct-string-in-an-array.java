class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap< String,Integer> f = new HashMap<>();
        HashMap<Integer,Integer> t = new HashMap<>();

        int n = arr.length;

        for(int i =0; i<n; i++){
           
            f.put(arr[i],f.getOrDefault(arr[i],0)+1);
        }

        int count = 0;

    
    for(int i =0 ; i<n; i++){
        if(f.get(arr[i])==1){
            count++;
        if(count==k){
            return arr[i];
        }


        }

       
    }
    return "";

  
        
    }
}