class Solution {
    public double findMaxAverage(int[] nums, int k) {
       /* int sum =0;
        for(int i=0;i<k;i++){
            sum=sum+nums[i];
        }
        double max = (double)sum/k;
        for(int i=k;i<nums.length;i++){
            sum = sum+nums[i]-nums[i-k];
            double avg= (double)sum/k;
            max = Math.max(max,avg);
          
        }
        return max;
        
    }
    */
    int sum =0;
    for(int i=0;i<k;i++){
        sum+=nums[i];
    }
    int maxSum = sum;
    int start = 0;
    int end = k;
    while(end<nums.length){
        sum-=nums[start];
        start++;
        sum+=nums[end];
        end++;
        maxSum = Math.max(maxSum,sum);

    }
    return (double)maxSum/k;
    }
}