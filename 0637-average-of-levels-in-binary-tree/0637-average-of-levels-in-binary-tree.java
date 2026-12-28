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
	public List<Double> averageOfLevels(TreeNode root) {
		List<Double> ans = new ArrayList<>();
		
		if(root == null) {
			return ans;
		}
		
		Queue<TreeNode> queue = new LinkedList<>();
		// Adding the Root Node in our Queue
		queue.offer(root);
		
		while(!queue.isEmpty()) {
			double avg = 0f;
			int size = queue.size();
			long total = 0;
			for(int i = 0 ; i < size ; i++) {
				TreeNode currentNode = queue.poll();
				total += currentNode.val;
				avg = (double) total/size;
            
				if(currentNode.left != null) {
					queue.offer(currentNode.left);
				}
				if(currentNode.right != null) {
					queue.offer(currentNode.right);
				}
			}
			ans.add(avg);
		}
		
		return ans;
    }
}