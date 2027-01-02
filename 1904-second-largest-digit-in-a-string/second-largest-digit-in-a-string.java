class Solution 
{
    public int secondHighest(String s) 
    {
        int len = s.length() , first = -1 , second = -1;

        for(int i = 0 ; i < len ; ++i)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                if((s.charAt(i)-'0') > first)
                {
                    second = first;
                    first = s.charAt(i)-'0';
                }
                else if(((s.charAt(i)-'0') > second) && (s.charAt(i)-'0') < first)
                    second = s.charAt(i)-'0';
            }
        }
        return second;
    }
}