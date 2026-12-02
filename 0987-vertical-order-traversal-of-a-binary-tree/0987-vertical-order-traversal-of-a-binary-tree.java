/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
import java.util.*;

class Solution {
    private record Entry(int col, int row, int val) {}

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;

        List<Entry> nodes = new ArrayList<>();
        dfs(root, 0, 0, nodes);

        nodes.sort((a, b) -> {
            if (a.col != b.col) return Integer.compare(a.col, b.col);
            if (a.row != b.row) return Integer.compare(a.row, b.row);
            return Integer.compare(a.val, b.val);
        });

        int currCol = nodes.get(0).col;
        List<Integer> colList = new ArrayList<>();
        for (Entry e : nodes) {
            if (e.col != currCol) {
                res.add(colList);
                colList = new ArrayList<>();
                currCol = e.col;
            }
            colList.add(e.val);
        }
        res.add(colList);
        return res;
    }

    private void dfs(TreeNode node, int row, int col, List<Entry> nodes) {
        if (node == null) return;
        nodes.add(new Entry(col, row, node.val));
        dfs(node.left, row + 1, col - 1, nodes);
        dfs(node.right, row + 1, col + 1, nodes);
    }
}