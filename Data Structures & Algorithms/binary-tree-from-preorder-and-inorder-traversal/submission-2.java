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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        //base condition: check if both are null
        if(preorder.length==0|| inorder.length==0) return null;

        //this is finding the mid of inorder which splits the left subtree and right subtree
        // the preorder[0] is the mid of inorder[0]
        TreeNode root=new TreeNode(preorder[0]); 
        int mid=-1; 
        for(int i=0;i<inorder.length;i++){ 
            if(preorder[0]==inorder[i]){ 
                mid=i; 
                break;
            }
        }

        //now we must just split the arrays for which we will use copyOfRange 
        int[] leftPreorderTree=Arrays.copyOfRange(preorder,1,mid+1) ;//copyOfRange does not include the +1 element
        int[] leftInorderTree=Arrays.copyOfRange(inorder,0,mid); 
        root.left=buildTree(leftPreorderTree,leftInorderTree); 

        int[] rightPreorderTree=Arrays.copyOfRange(preorder,mid+1,preorder.length); 
        int[] rightInorderTree=Arrays.copyOfRange(inorder,mid+1,inorder.length); 
        root.right=buildTree(rightPreorderTree,rightInorderTree); 

        return root;
    }
}