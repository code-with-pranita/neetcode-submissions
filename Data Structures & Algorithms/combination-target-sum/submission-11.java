class Solution {
  
        
        List<Integer> current=new ArrayList<>();

     List<List<Integer>> result=new ArrayList<>();

     public List<List<Integer>> combinationSum(int[] nums,int target){
 backtrack(nums,target,0);
 return result;
     }
     public void backtrack(int[] nums,int target,int i){
        if(target==0){
            result.add(new ArrayList<>(current));
            return;
        }
        if(target<0){
            return;
        }
        for(int j=i;j<nums.length;j++){
            current.add(nums[j]);
            backtrack(nums,target-nums[j],j);
            current.remove(current.size()-1);
        
        }
     }
    }


