
from collections import deque

class Solution(object):
    def predictPartyVictory(self, senate):
        r = deque()
        d = deque()
        n = len(senate)
        for i in range(n):
            if senate[i] == 'R':
                r.append(i)
            else:
                d.append(i)
        while r and d:
            a = r.popleft()
            b = d.popleft()
            if a < b:
                r.append(a + n)
            else:
                d.append(b + n)
        if r:
            return "Radiant"
        return "Dire"
