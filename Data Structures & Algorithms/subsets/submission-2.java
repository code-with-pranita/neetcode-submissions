class Solution {

     
     List<Integer> current=new ArrayList<>();

     List<List<Integer>> result=new ArrayList<>();
         public List<List<Integer>> subsets(int[] nums) {
      backtrack(nums,0);
     return result;
      } 
      public void backtrack(int[]nums,int i) {
        if(i==nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        //Include
        current.add(nums[i]);
        backtrack(nums,i+1);

        //undo
        current.remove(current.size()-1);

        backtrack(nums,i+1);
      }   }

