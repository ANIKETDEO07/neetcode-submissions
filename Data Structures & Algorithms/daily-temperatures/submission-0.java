class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
    int n= temperatures.length;
     int [] result = new int[n];
     int j; 
    //  int count=0;
    for(int i=0; i<n; i++){
        // j=i!=n-1?i+1:i;
        j=i+1;
        while(j<n){
            if(temperatures[i]<temperatures[j])
                break;
            
            else{
                j++;
                // count++;
            }
        }
        if(j==n) result[i]=0;
        else
        result[i]=j-i;
        // count=0;

    }
    return result;

    }
}
