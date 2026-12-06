class Solution {
    fun isValidSudoku(board: Array<CharArray>): Boolean {
        val rows = List(9){hashSetOf<Char>()}
        val cols = List(9){hashSetOf<Char>()}
        val sqrts = List(9){hashSetOf<Char>()}

        for(i in 0 until 9){
            for(j in 0 until 9){
                val char = board[i][j]
                if(char == '.') continue
                if(rows[i].contains(char) || cols[j].contains(char)
                || sqrts[(i/3)*3+j/3].contains(char)){
                    return false
                }
                rows[i].add(char)
                cols[j].add(char)
                sqrts[(i/3)*3+j/3].add(char)
            }
        }
        return true
    }
}
