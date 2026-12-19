class Solution(object):
    def lastRemaining(self, n):
        first = 1
        gap = 1
        count = n
        from_left = True

        while count > 1:
            if from_left or count %2 ==1:
                first += gap

            count //= 2
            gap *= 2
            from_left = not from_left
        return first
