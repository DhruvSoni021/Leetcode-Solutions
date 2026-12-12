class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        f(1,n,k,ans,new ArrayList<>());
        return ans;
    }
    public void f(int ind,int n, int k,List<List<Integer>> ans ,List<Integer> arr)
    {
        if(arr.size()==k)
        {
            ans.add(new ArrayList<>(arr));
            return;
        }
        for(int i=ind;i<=n;i++)
        {
            arr.add(i);
            f(i+1,n,k,ans,arr);
            arr.remove(arr.size()-1);
        }
    }
}