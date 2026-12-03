class Solution {
    fun productExceptSelf(nums: IntArray): IntArray {
        val n = nums.size
        val pref = IntArray(n)
        val suf = IntArray(n)
        val prod = IntArray(n)
        pref[0] = 1
        suf[n-1] = 1
        for(i in 1 .. n-1){
            pref[i] = pref[i-1] * nums[i-1]
        }
        for(i in n-2 downTo 0){
            suf[i] = suf[i+1] * nums[i+1]
        }

        for(i in 0.. n-1){
            prod[i] = pref[i] * suf[i]
        }

        return prod
    }
}
