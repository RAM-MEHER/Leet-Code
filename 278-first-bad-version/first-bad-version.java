/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl 
{
    public int firstBadVersion(int n) 
    {
        int low = 1 , high = n , prevMid = 0 , mid = low + (high-low)/2;

        while(low <= high)
        {
            mid = low + (high-low)/2;

            if(isBadVersion(mid))
            {
                high = mid-1;
                prevMid = mid;
            }
            else
                low = mid+1;
        }
        return prevMid;
    }
}