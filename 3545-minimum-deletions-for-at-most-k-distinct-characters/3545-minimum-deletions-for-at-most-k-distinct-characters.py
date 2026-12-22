class Solution(object):
    def minDeletion(self, s, k):
        """
        :type s: str
        :type k: int
        :rtype: int
        """
        di = {}

        for ch in s :
            if ch in di : di[ch] += 1
            else : di[ch] = 1
        
        if k >= len(di) : return 0

        sorted_di = sorted(di.items(), key=lambda x: x[1])
        
        count = 0
        remove = len(sorted_di) - k

        for key, value in sorted_di:

            if remove == 0 : break
            count += value
            remove -= 1
            
        return count
