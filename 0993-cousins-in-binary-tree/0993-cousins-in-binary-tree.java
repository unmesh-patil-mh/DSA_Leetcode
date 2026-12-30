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
    public boolean isCousins(TreeNode root, int x, int y) {
        TreeNode xx = findNode(root,x);
        TreeNode yy = findNode(root,y);
        
        return(
        		(level(root,xx,0) == level(root,yy,0) && (!isSiblings(root,xx,yy)))
        );
    }
    
    public TreeNode findNode(TreeNode node , int a) {
    	if(node == null) {
    		return null;
    	}
    	
    	if(node.val == a) {
    		return node;
    	}
    	
    	TreeNode n = findNode(node.left,a);
    	if(n != null) {
    		return n;
    	}
    	return findNode(node.right,a);
    }
    
    public int level(TreeNode node ,TreeNode a , int lvl) {
    	if(node == null) {
    		return 0;
    	}
    	
    	if(node == a) {
    		return lvl;
    	}
    	
    	int l =  level(node.left,a,lvl+1);
    	if(l != 0) {
    		return l;
    	}
    	
    	return level(node.right,a,lvl+1);
    }
    
    public boolean isSiblings(TreeNode node , TreeNode a , TreeNode b) {
    	if(node == null) {
    		return false;
    	}
    	
    	return(
    		(node.left == a && node.right == b) || (node.left == b && node.right == a)	
    		|| isSiblings(node.left,a,b) || isSiblings(node.right,a,b)
    	);
    }
}