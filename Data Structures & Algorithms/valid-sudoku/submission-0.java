class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> cols = new HashMap<>();
        Map<Integer, Set<Character>> rows = new HashMap<>();
        Map<Integer, Set<Character>> squares = new HashMap<>();

        for(int r = 0; r < 9; r++)
        {
            for(int c = 0; c < 9; c++)
            {
                int box = (r / 3) * 3 + (c / 3);

                rows.computeIfAbsent(r, k -> new HashSet<>());
                cols.computeIfAbsent(c, k -> new HashSet<>());
                squares.computeIfAbsent(box, k -> new HashSet<>());

                if(board[r][c] == '.')
                    continue;
                if(rows.get(r).contains(board[r][c]) || cols.get(c).contains(board[r][c]) ||squares.get(box).contains(board[r][c]))
                        return false;
                
                rows.get(r).add(board[r][c]);
                cols.get(c).add(board[r][c]);
                squares.get(box).add(board[r][c]);
            }

        }
        return true;


        
    }
}
