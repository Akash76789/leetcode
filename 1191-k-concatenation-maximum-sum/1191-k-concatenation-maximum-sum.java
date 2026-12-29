class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {
        int n = arr.length;
        long  sum = 0;
        long prefix = 0; long maxprefix = 0;
        long suffix = 0; long maxsuffix = 0;
        long bestending = 0; long res = 0;


        for(int i =0; i<n; i++){
            // total sum of original array 
            sum+= arr[i];
            // maximum prefix sum
            prefix+=arr[i];
            maxprefix = Math.max(prefix,maxprefix);

           // maxmimum subarary sum // kadane algorithm
            long previousbestending = bestending;
            long v1 =  previousbestending + arr[i];
            long v2 = arr[i];
            bestending = Math.max(v1,v2);
            res = Math.max(res,bestending);

        }

       // calculate maximum suffixsum
        for(int i = n-1;i>=0; i--){
          suffix+= arr[i];
          maxsuffix =Math.max(suffix,maxsuffix);
        }

        if(k==1){
            return (int)(res %1000000007 );
        }

      long middlesum = Math.max(sum,0)*(k-2);

      long crossum = maxprefix + middlesum + maxsuffix;

    long ans = Math.max(crossum,res);

    return (int)( ans %1000000007 );
        



    }
}