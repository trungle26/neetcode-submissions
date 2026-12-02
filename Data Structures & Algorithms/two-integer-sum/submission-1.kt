class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val idxs = mutableMapOf<Int, Int>()
        for(i in 0..nums.size-1){
            val subtract = target - nums[i]
            if(subtract in idxs){
                return intArrayOf(idxs[subtract]!!, i)
            }
            else {
                idxs.put(nums[i]!!, i)
            }
        }
        return intArrayOf()
    }
}
