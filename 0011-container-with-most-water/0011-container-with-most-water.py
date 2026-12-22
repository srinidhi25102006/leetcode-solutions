class Solution(object):
    def maxArea(self, height):
        """
        :type height: List[int]
        :rtype: int
        """
        n=len(height)
        j=n-1
        i=0
        ans=0
        while i<j:
            w=j-i
            h=min(height[i],height[j])
            area=w*h
            ans = max(ans,area)
            if height[i]<height[j]:
                i+=1
            else:
                j-=1
        return ans 
        