class Solution {
    fun isPalindrome(s: String): Boolean {
        val str = preprocess(s)
        var i= 0
        var j = s.length-1
        while(i<j){
            while(i<j && !isValid(str[i])) i++
            while(i<j && !isValid(str[j])) j--
            if(str[i] != str[j]){
                return false
            }
            i++
            j--
        }
        return true
    }

    fun isValid(c: Char): Boolean{
        if(c in 'a'..'z' || c in '0'..'9') return true
        else return false
    }

    fun preprocess(s: String): String {
        val res = StringBuilder("")
        for(char in s){
            var c = char
            if(c in 'A'..'Z'){
                c = c - ('A'-'a')
            }
            res.append(c)
        }

        return res.toString()
    }
}
