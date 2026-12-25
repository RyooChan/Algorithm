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
    private List<Integer> ans = new ArrayList<>();

    public List<Integer> rightSideView(TreeNode root) {
        // 모든 depth 보면서 하나씩 넣는다.
        // 그 depth 와 거기에 있는 값을 하나씩 기입
        // 그리고 왼쪽으로 가면서 넣어두고, 이미 있으면 대체
        // 왼 -> 오 이렇게 간다. 그러면 무조건 같은 Depth 라면 새로운 값이 더 오른쪽에 있다.

        if(root != null) fun(0, root);

        return ans;
    }

    private void fun(int depth, TreeNode now) {
        // 무조건 나중에 돌아가는 fun 의 값이 오른쪽이 된다.
        // 값이 있으면 대체, 없으면 넣기.
        boolean exists = ans != null && depth >= 0 && depth < ans.size();
        if(exists) ans.set(depth, now.val);
        else ans.add(depth, now.val);

        if(now.left != null) {
            fun(depth+1, now.left);
        }

        if(now.right != null) {
            fun(depth+1, now.right);
        }
    }
}
