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
    public List<List<Integer>> levelOrder(TreeNode root) {
    	List<List<Integer>> result = new ArrayList<>();
    	
    	// Base Condition
    	if(root == null) {
    		return result;
    	}
    	
    	// Create a Queue to Store all the values
    	Queue<TreeNode> queue = new LinkedList<>();
    	queue.offer(root);
    	
    	while(!queue.isEmpty()) {
    		int currentsize = queue.size(); // Storing the current size of queue
    		List<Integer> currentlvl = new ArrayList<>(currentsize);
    		for(int i = 0 ; i < currentsize ; i++) {
    			TreeNode CurrentItem = queue.poll();
    			currentlvl.add(CurrentItem.val);
    			// Adding Left And Right Node in Queue
    			if(CurrentItem.left != null) {
    				queue.offer(CurrentItem.left);
    			}
    			if(CurrentItem.right != null) {
    				queue.offer(CurrentItem.right);
    			}
    		}
    		result.add(currentlvl);
    	}
    	
    	
    	return result;
    }
}