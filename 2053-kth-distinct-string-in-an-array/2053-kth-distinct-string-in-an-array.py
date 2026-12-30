class Solution(object):
    def kthDistinct(self, arr, k):
        """
        :type arr: List[str]
        :type k: int
        :rtype: str
        """
        count=0
        for i in arr:
            if arr.count(i) == 1 :
                count+=1
                if count == k:
                    return i
        return ""