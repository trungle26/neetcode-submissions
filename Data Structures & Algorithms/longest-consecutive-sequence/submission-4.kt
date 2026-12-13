class Solution {
    fun longestConsecutive(nums: IntArray): Int {
        if(nums.size == 0) return 0
        val set = nums.toSet()
        val size = nums.size
        var maxLength = 1
        for(i in 0 until size){
            if(!set.contains(nums[i] -1)) {
                var ptr = nums[i]
                var length = 1
                while(set.contains(++ptr)){
                    length++
                }
                maxLength = max(maxLength, length)
            }
        }
        return maxLength
    }
}
