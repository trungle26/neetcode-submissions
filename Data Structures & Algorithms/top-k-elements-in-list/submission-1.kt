class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        val count = mutableMapOf<Int,Int>()
        val freq = List(nums.size +1){mutableListOf<Int>()}
        for(num in nums){
            count[num] = count.getOrDefault(num, 0) + 1
        }

        for((key, value) in count){
            freq[value].add(key)
        }
        val topK = mutableListOf<Int>()
        for(i in freq.size -1 downTo 1){
            for (num in freq[i]){
                topK.add(num)
                if(topK.size == k) return topK.toIntArray()
            }
        }
        return topK.toIntArray()
    }
}
