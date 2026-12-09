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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res=new ArrayList<>(); 

        Queue<TreeNode> q=new LinkedList<>(); 

        q.add(root); 

        if(root ==null) return res;
        while(!q.isEmpty()){
            TreeNode rightSide=null;
            //the code below still gives 3 in level order 1 of exmaple 1 because of the for loop (iterates 2 times)
            for(int i=q.size();i>0;i--){ 
                    TreeNode node=q.poll();
                    rightSide=node;
                    if(node.left!=null)q.add(node.left);
                    if(node.right!=null)q.add(node.right);
                
            }
            if(rightSide!=null){ 
                res.add(rightSide.val);
            }
        }

        return res;
    }
}
