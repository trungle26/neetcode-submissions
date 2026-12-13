class Solution {
    fun longestConsecutive(nums: IntArray): Int {
        val size = nums.size
        val mp = HashMap<Int,Int>(size)
        var res = 0

        for(num in nums){
            if(mp.containsKey(num)) continue
            val left = mp.getOrDefault(num-1,0)
            val right = mp.getOrDefault(num+1,0)
            val sum = left + right + 1
            mp[num] = sum
            mp[num-left] = sum
            mp[num+right] = sum
            res = maxOf(res,sum)
        }

        return res
    }
}
