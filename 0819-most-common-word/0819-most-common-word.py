class Solution(object):
    def mostCommonWord(self, paragraph, banned):
        """
        :type paragraph: str
        :type banned: List[str]
        :rtype: str
        """
        di = {}

        paragraph = paragraph.lower()

        for ch in "!?',;.":
            paragraph = paragraph.replace(ch, " ")

        for word in paragraph.split():
            if word not in banned:
                di[word] = di.get(word, 0) + 1

        return max(di, key=di.get)
