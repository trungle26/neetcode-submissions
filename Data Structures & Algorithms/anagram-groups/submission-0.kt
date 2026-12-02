class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val map = mutableMapOf<List<Int>,MutableList<String>>()

        for(item in strs){
            val freq = MutableList<Int>(26) {0}
            for(char in item){
                freq[char - 'a']++
            }
            map.getOrPut(freq) {mutableListOf<String>()}.add(item)
        }

        return map.values.toList()
    }
}
