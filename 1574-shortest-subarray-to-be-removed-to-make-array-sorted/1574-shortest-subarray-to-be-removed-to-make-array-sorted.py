class Solution(object):
    def findLengthOfShortestSubarray(self, arr):
        """
        :type arr: List[int]
        :rtype: int
        """
        n=len(arr)
        i = 0
        while i < n - 1 and arr[i] <= arr[i + 1]:
            i += 1
        if n-1==i:
            return 0
        j=n-1
        while j>0 and arr[j]>=arr[j-1]:
            j-=1
        ans=min(n-i-1,j)
        r=j
        l=0
        while l<=i and r<n:
            if arr[l]<=arr[r]:
                ans=min(ans,r-l-1)
                l+=1
            else:
                r+=1
        return ans
            