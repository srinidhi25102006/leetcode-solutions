
class Solution(object):
    def characterReplacement(self, s, k):
        d = {}
        i = 0
        mx = 0
        ans = 0
        for j in range(len(s)):
            d[s[j]] = d.get(s[j], 0) + 1
            mx = max(mx, d[s[j]])
            while (j - i + 1) - mx > k:
                d[s[i]] -= 1
                i += 1
            ans = max(ans, j - i + 1)
        return ans
