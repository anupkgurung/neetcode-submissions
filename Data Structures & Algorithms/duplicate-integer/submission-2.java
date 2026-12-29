class Solution {
    public boolean hasDuplicate(int[] nums) {
        // Arrays.sort(nums);
        // int currentValue = 0;
        // boolean hasDuplicate=false;
        // boolean isFirst=true;
        // for(int i : nums){
        //     if(isFirst){
        //         currentValue=i;
        //         isFirst=false;
        //     }else{
        //         if(currentValue == i){
        //             hasDuplicate = true;
        //             return hasDuplicate;
        //         }else{
        //             currentValue=i;
        //         }
        //     }
            
        // }
        // return hasDuplicate;

        //Better way less time
        HashSet<Integer> dataSet = new HashSet<Integer>();
        for(int i : nums){
            if(!dataSet.add(i)){
                return true;
            }            
        }
        return false;
    }
}