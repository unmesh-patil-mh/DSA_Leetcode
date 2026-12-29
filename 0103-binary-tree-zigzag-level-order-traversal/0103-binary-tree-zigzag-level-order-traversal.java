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
	public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
		List<List<Integer>> result = new ArrayList<>();
		
		// Base Condition for tree Node
		if(root == null) {
			return result;
		}
		
		// Creating the Queue to store the values
		Deque<TreeNode> queue = new LinkedList<>();
		queue.offer(root); // Storing the Root in Our Queue
		int height = 1;
		
		// Loop till our Queue is empty
		while(!queue.isEmpty()) {
			List<Integer> list = new ArrayList<>();
			int size = queue.size();

			for(int i = 0 ; i < size ; i++) {			
				if(height % 2 != 0) {
					TreeNode item = queue.pollFirst();
					list.add(item.val);
					if(item.left != null) {
						queue.offerLast(item.left);
					}
					if(item.right != null) {
						queue.offerLast(item.right);
					}
				}
				if(height % 2 == 0) {
					TreeNode item = queue.pollLast();
					list.add(item.val);
					if(item.right != null) {
						queue.offerFirst(item.right);
					}
					if(item.left != null) {
						queue.offerFirst(item.left);
					}
				}
			}
			result.add(list);
            height++;
		}
		
		return result;
    }
}