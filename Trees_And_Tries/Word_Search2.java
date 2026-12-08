import java.util.*;

class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }

    private static final int[][] DIRS = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public List<String> findWords(char[][] board, String[] words) {
        List<String> result = new ArrayList<>();
        if (board == null || board.length == 0 || board[0].length == 0 || words.length == 0) {
            return result;
        }

        TrieNode root = buildTrie(words);
        int rows = board.length;
        int cols = board[0].length;

        int r = 0;
        while (r < rows) {
            int c = 0;
            while (c < cols) {
                char ch = board[r][c];
                int idx = ch - 'a';
                if (root.children[idx] != null) {
                    dfs(board, r, c, root, result);
                }
                c++;
            }
            r++;
        }

        return result;
    }

    private TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String w : words) {
            TrieNode curr = root;
            int i = 0;
            while (i < w.length()) {
                int idx = w.charAt(i) - 'a';
                if (curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                }
                curr = curr.children[idx];
                i++;
            }
            curr.word = w;
        }
        return root;
    }

    private void dfs(char[][] board, int r, int c, TrieNode parent, List<String> result) {
        char ch = board[r][c];
        if (ch == '#') {
            return;
        }

        TrieNode curr = parent.children[ch - 'a'];
        if (curr == null) {
            return;
        }

        if (curr.word != null) {
            result.add(curr.word);
            curr.word = null; 
        }

        board[r][c] = '#';

        int d = 0;
        while (d < DIRS.length) {
            int nr = r + DIRS[d][0];
            int nc = c + DIRS[d][1];
            if (nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length && board[nr][nc] != '#') {
                dfs(board, nr, nc, curr, result);
            }
            d++;
        }

        board[r][c] = ch;

       
        if (curr.word == null && isLeaf(curr)) {
            parent.children[ch - 'a'] = null;
        }
    }

    private boolean isLeaf(TrieNode node) {
        int i = 0;
        while (i < 26) {
            if (node.children[i] != null) {
                return false;
            }
            i++;
        }
        return true;
    }
}
