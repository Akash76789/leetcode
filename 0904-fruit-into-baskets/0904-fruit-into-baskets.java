class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer,Integer>f = new HashMap<>();
        int maxlength = Integer.MIN_VALUE;

        int low = 0;
        int n = fruits.length;
        for(int high = 0; high<n; high++ ){
            f.put(fruits[high],f.getOrDefault(fruits[high],0)+1);
            while(f.size()>2){
             
             f.put(fruits[low],f.get(fruits[low])-1);
             if(f.get(fruits[low])==0){
                f.remove(fruits[low]);
             }
             low++;

            }

            int length = high - low + 1;
             maxlength = Math.max(length , maxlength);

        }

        return maxlength;
        
    }
}