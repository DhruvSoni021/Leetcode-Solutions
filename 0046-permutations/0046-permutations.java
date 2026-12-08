class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        f(0,nums,ans);
        return ans;
    }
    public void f(int ind,int[] nums,List<List<Integer>> ans)
    {
        if(ind == nums.length)
        {
            List<Integer> ds = new ArrayList<>();
            for(int ele:nums)
            {
                ds.add(ele);
            }
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=ind;i<nums.length;i++)
        {
            swap(i,ind,nums);
            f(ind+1,nums,ans);
            swap(i,ind,nums);
        }
    }
    public void swap(int i,int j,int[] nums)
    {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
    }


    // public List<List<Integer>> permute(int[] nums) {
    //     List<List<Integer>> ans = new ArrayList<>();
    //     List<Integer> ds = new ArrayList<>();
    //     boolean[] freq = new boolean[nums.length];
    //     f(nums,freq,ds,ans);
    //     return ans;
    // }
    // public void f(int[] nums,boolean[] freq,List<Integer> ds,List<List<Integer>> ans)
    // {
    //     if(ds.size()==nums.length)
    //     {
    //         ans.add(new ArrayList<>(ds));
    //         return;
    //     }
    //     for(int i=0;i<nums.length;i++)
    //     {
    //         if(freq[i]==false)
    //         {
    //             freq[i] = true;
    //             ds.add(nums[i]);
    //             f(nums,freq,ds,ans);
    //             ds.remove(ds.size()-1);
    //             freq[i]=false;
    //         }
    //     }
    // }
}