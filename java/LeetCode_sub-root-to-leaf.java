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
    int ans = 0;

    public int sumNumbers(TreeNode root) {
        // 왼쪽으로 끝까지 가면서 확인
        // 오른쪽으로 끝까지 가면서 확인
        // 왼쪽에 있으면 가면서 하나씩 넣어준다.
        // 그러면 이걸 어떻게 더해주는가?

        // 현재값 왼쪽에 하나 더해준다. val 을
        make(0, root);
        return ans;
    }

    private void make(int before, TreeNode now) {
        // 10 올려주고 진행
        before *= 10;
        before += now.val;

        if(now.left != null) {
            // 왼쪽으로 이동
            make(before, now.left);
        }
        if(now.right != null) {
            // 오른쪽으로 이동
            make(before, now.right);
        }

        // 이게 더이상의 자식이 없다면
        if(now.left == null && now.right == null) {
            ans += before;
        }
    }
}
