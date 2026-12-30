class Solution 
{
    public String kthDistinct(String[] arr, int k) 
    {
        Map<String , Boolean> map = new LinkedHashMap<>();

        for(int i = 0 ; i < arr.length ; ++i)
        {
            if(map.containsKey(arr[i]))
                map.put(arr[i] , false);
            else
                map.put(arr[i] , true);
        }
        for(Map.Entry<String , Boolean> entry : map.entrySet())
        {
            if(entry.getValue())
                --k;
            if(k == 0)
                return entry.getKey();
        }
        return "";
    }
}