class Solution(object):
    def maximumSumOfHeights(self, heights):
        """
        :type heights: List[int]
        :rtype: int
        """
        n=len(heights)
        ans=0
        for i in range(n):
            a=heights[:]
            s=heights[i]
            for j in range(i-1,-1,-1):
                a[j]=min(a[j],a[j+1])
                s+=a[j]
            for j in range(i+1,n):
                a[j]=min(a[j],a[j-1])
                s+=a[j]
            ans=max(ans,s)
        return ans