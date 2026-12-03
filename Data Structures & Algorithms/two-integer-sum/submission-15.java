class Solution {
    public int[] twoSum(int[] arr, int target) {
//       int j=arr.length-1;
//         int i=0;
//         // arr.sort;

//         while(i<j){
//         int sum=arr[i]+arr[j];
//          if(target<sum){
//             j--;
//          } 
//          else if(target>sum){
//             i++;
//          }
//          else{
//              return new int[]{i+1,j+1};
//          }
//         }
//        return new int[]{};
        
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int ans=target-arr[i];
            if(map.containsKey(ans)){
                return new int[]{map.get(ans),i};
            }
           map.put(arr[i],i);
        }
         return new int[]{};
 }
 
}