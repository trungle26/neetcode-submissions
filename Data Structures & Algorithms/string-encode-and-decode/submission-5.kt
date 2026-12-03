class Solution {

    fun encode(strs: List<String>): String {
        return buildString {
            for(str in strs){
                append("${str.length}#$str")
            }
        }
    }

    fun decode(str: String): List<String> {
        val list = mutableListOf<String>()
        var i = 0
        var j = 0
        while(i < str.length){
            j = i
            while(str[j] != '#')j++
            val size = str.substring(i..<j).toInt()
            i = j + size
            list.add(str.substring(j+1..i))
            i++
        }
        return list
    }
}
