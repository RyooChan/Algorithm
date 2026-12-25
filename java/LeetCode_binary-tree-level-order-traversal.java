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
class Solution {
    private List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> levelOrder(TreeNode root) {
        if(root != null) fun(0, root);
        return ans;
    }

    private void fun(int depth, TreeNode node) {
        List<Integer> now = new ArrayList<>();

        // 이미 해당 depth 에 뭔가 존재한다면
        boolean exists = ans != null && depth >= 0 && depth < ans.size();
        if (exists) {
            // 그 값을 가져와서 오른쪽 값을 더해서 넣기
            now = ans.get(depth);
            now.add(node.val);
            ans.set(depth, now);
        } else {
            // 따로 존재하는게 없으면 최초 넣기
            now.add(node.val);
            ans.add(depth, now);
        }

        // 왼쪽부터 확인
        if(node.left != null) {
            fun(depth + 1, node.left);
        }

        if(node.right != null) {
            fun(depth + 1, node.right);
        }
    }
}
