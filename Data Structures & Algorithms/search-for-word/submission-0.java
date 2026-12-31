class Solution {
        public boolean exist(char[][] board, String word) {
                int rows = board.length;
                        int cols = board[0].length;

                                for (int r = 0; r < rows; r++) {
                                            for (int c = 0; c < cols; c++) {
                                                            // Start DFS if the first character matches
                                                                            if (board[r][c] == word.charAt(0) && dfs(board, word, r, c, 0)) {
                                                                                                return true;
                                                                                                                }
                                                                                                                            }
                                                                                                                                    }
                                                                                                                                            return false;
                                                                                                                                                }

                                                                                                                                                    private boolean dfs(char[][] board, String word, int r, int c, int idx) {
                                                                                                                                                            // Base case: all characters matched
                                                                                                                                                                    if (idx == word.length()) {
                                                                                                                                                                                return true;
                                                                                                                                                                                        }

                                                                                                                                                                                                // Check boundaries and character match
                                                                                                                                                                                                        if (r < 0 || r >= board.length || 
                                                                                                                                                                                                                    c < 0 || c >= board[0].length || 
                                                                                                                                                                                                                                board[r][c] != word.charAt(idx)) {
                                                                                                                                                                                                                                            return false;
                                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                                            // Temporarily mark the cell as visited
                                                                                                                                                                                                                                                                    char temp = board[r][c];
                                                                                                                                                                                                                                                                            board[r][c] = '#';

                                                                                                                                                                                                                                                                                    // Explore all 4 directions
                                                                                                                                                                                                                                                                                            boolean found = dfs(board, word, r + 1, c, idx + 1) ||
                                                                                                                                                                                                                                                                                                                    dfs(board, word, r - 1, c, idx + 1) ||
                                                                                                                                                                                                                                                                                                                                            dfs(board, word, r, c + 1, idx + 1) ||
                                                                                                                                                                                                                                                                                                                                                                    dfs(board, word, r, c - 1, idx + 1);

                                                                                                                                                                                                                                                                                                                                                                            // Backtrack: restore the original character
                                                                                                                                                                                                                                                                                                                                                                                    board[r][c] = temp;

                                                                                                                                                                                                                                                                                                                                                                                            return found;
                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                }


