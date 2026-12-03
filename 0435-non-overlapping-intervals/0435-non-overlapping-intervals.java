class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int count =0;
        int n = intervals.length;
        Arrays.sort(intervals,(x,y)-> x[1]-y[1]);
        int end = intervals[0][1];
        for (int i=1 ; i<n;i++){
            if(intervals[i][0]<end){
                count++;
            }else{
                end = intervals[i][1];
            }
        }
        return count;

    }
}