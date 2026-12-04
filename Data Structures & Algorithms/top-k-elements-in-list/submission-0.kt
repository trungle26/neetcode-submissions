class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val freq = mutableMapOf<Int,Int>()
        for(num in nums){
            freq[num] = freq.getOrDefault(num, 0) + 1
        }

        val sorted = freq.toList()
                        .sortedByDescending{it.second}
                        .map{it.first}
                        .take(k)
        return sorted.toIntArray()
    }
}
