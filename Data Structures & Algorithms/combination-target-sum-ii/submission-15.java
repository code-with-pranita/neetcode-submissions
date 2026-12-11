class Solution {
   
        
         List<Integer> current=new ArrayList<>();
         List<List<Integer>> result=new ArrayList<>();
  public List<List<Integer>> combinationSum2(int []no,int target){
    Arrays.sort(no);
    backtrack( no, target,0);
    return result;
  }
  public void backtrack(int[] no,int target,int i){
    if(target==0){
        result.add(new ArrayList<>(current));
        return;
    }
    if(target<0){
        return;
    }
    for(int j=i;j<no.length;j++){
        if(j>i && no[j]==no[j-1]){
            continue;
        }
        current.add(no[j]);
        backtrack(no,target-no[j],j+1);
        current.remove(current.size()-1);
    }

  }
    }

