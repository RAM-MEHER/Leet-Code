class Solution {
public:
    int maximumSaleItems(vector<vector<int>>& it, int b) {
        int n=it.size();
        vector<int>f,p;
        for(int i=0;i<n;i++)
            {
                f.push_back(it[i][0]);
                p.push_back(it[i][1]);
                
            }
        int minn=*min_element(p.begin(),p.end());
        vector<int>g(n,1);
        for(int i=0;i<n;i++)
            {
                for(int j=0;j<n;j++)
                    {
                        if(i!=j&&f[j]%f[i]==0)
                            g[i]++;
                    }
            }
        vector<int>dp(b+1,0);
        for(int i=0;i<n;i++)
            {
                for(int j=b;j>=p[i];j--)
                    {
                        dp[j]=max(dp[j],dp[j-p[i]]+g[i]);
                    }
            }
        int ans=0;
        for(int s=0;s<=b;s++)
            {
                int rem=b-s;
                int ext=rem/minn;
                ans=max(ans,dp[s]+ext);
            }
        return ans;
    }
};