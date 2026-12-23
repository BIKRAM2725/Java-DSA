class Solution:
    def gcdOfStrings(self, str1: str, str2: str) -> str:

        if str1 + str2 != str2 + str1 :
            return ""
        
        return str1[:self.helper(len(str1), len(str2))]
    
    def helper(self, a: int, b: int) -> int:
        
        result = 0

        for i in range(1 , a+1):

            if a % i == 0 and b % i == 0:
                result = i
        
        return result


        
        