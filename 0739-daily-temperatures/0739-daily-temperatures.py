class Solution(object):
    def dailyTemperatures(self, temperatures):
        """
        :type temperatures: List[int]
        :rtype: List[int]
        """
        ans=[0]*len(temperatures)
        st=[]
        for i in range(len(temperatures)):
            while st and temperatures[i] > temperatures[st[-1]]:
                j=st.pop()
                ans[j]=i-j
            st.append(i)
        return ans