class Solution(object):
    def subarraySum(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        d={0:1}
        ans =0
        s=0
        for i in nums:
            s+=i
            if s-k in d:
                ans+=d[s-k]
            d[s]=d.get(s,0)+1
        return ans