class Solution {
    public String reverseVowels(String s) {

        char[] ch = s.toCharArray();

        int left = 0;
        int right = s.length()-1;

        while(left < right )
        {
            while(left < right && !isVowel(ch[left])) left++;
            while(left < right && !isVowel(ch[right])) right--;

            if(isVowel(ch[left]) && isVowel(ch[right]))
            {
                char temp = ch[left];
                ch[left] = ch[right];
                ch[right] = temp;
                left++;
                right--;
            }
        }
        return new String(ch);
        
    }
    public boolean isVowel(char a)
    {
        char cha = Character.toLowerCase(a);

        return cha == 'a' || cha == 'e' || cha == 'i' || cha == 'o' || cha == 'u';
    }

}