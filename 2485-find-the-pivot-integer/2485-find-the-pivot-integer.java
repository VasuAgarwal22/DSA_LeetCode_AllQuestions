class Solution {
    public int pivotInteger(int n) {
        int start = 1;
        int end = n;
        int totalSum = n*(n+1)/2;
        while(start<=end){
            int mid = (start+end)/2;
            int leftSum = mid*(mid+1)/2;
            int rightSum = totalSum- (leftSum-mid);
            if(leftSum == rightSum){
                return mid;
            }else if(leftSum<rightSum){
                start = mid + 1;
            }else{
              end = mid - 1;;
            }
        }
        return -1;
    }
}