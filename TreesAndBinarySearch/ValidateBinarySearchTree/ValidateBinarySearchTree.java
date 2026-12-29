public class ValidateBinarySearchTree {

    public static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val){
            this.val=val;
        }
    }

    public static void main(String[] args){
        //input
//                 8
//                / \
//               4   12
//              / \  / \
//             2  6 10 14
      //ouput
      // True
     TreeNode root = new TreeNode(8);

     root.left=new TreeNode(4);
     root.left.left=new TreeNode(2);
     root.left.right=new TreeNode(6);

     root.right=new TreeNode(12);
     root.right.left=new TreeNode(10);
     root.right.right=new TreeNode(14);


     boolean isBinaryTree = basic_solution(root);
     // (8, min- minX , maxX) -at first tis long
     // leftvalid = (4 , minX, 8)
     // 4  ->
     //4 left valid  -> (2, minX, 4)
     //4 right valid ->  (6, 4, 8)

     // 8
     // rightValid =  (12, 8, maxX)
     System.out.println("Is Binary Tree : "+ isBinaryTree);
    }

    public static boolean basic_solution(TreeNode root){
        return validateBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    //logic
    // The current node must be inside the range allowed by all of its ancestors.
    // left child < current < right child
    //  for 2 ((less then 2)   ,5 )  -> left range can be less than 2, and right range can between 2 to 5
    public static boolean validateBST(TreeNode root, long min, long max){
      // If there is no node, this part of the tree is valid.
      if(root == null){
          return true;
      }

      if(root.val <= min || root.val >= max){
          return false;
      }
        // Everything in the LEFT subtree must be smaller
        // than the current node.
        // So the maximum allowed value becomes node.val.
        boolean leftValid =  validateBST(root.left, min, root.val);
        // Everything in the RIGHT subtree must be greater
        // than the current node.
        //
        // So the minimum allowed value becomes node.val.
        boolean rightValid = validateBST(root.right, root.val, max);
        // Both subtrees must satisfy the BST rules.
        return leftValid && rightValid;
    }
}
