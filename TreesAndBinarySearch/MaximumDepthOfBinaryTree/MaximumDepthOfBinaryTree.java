public class MaximumDepthOfBinaryTree {

    public static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val){
            this.val=val;
        }

    }


    public static void main(String[] args){
//          1
//        /   \
//        2     3
//       / \
//      4   5
        //output = 3 (form 1-2-4 ) so depth is 3
        TreeNode root = new TreeNode(1);
        root.left=new TreeNode(2);
        root.right=new TreeNode(3);
        root.left.left=new TreeNode(4);
        root.left.right=new TreeNode(5);

        int maxDepth = MaximumDepthOfBinaryTree.basic_approach(root);
        System.out.print("Maximum depth is : "+ maxDepth);

    }

    //logic
    //first create treenode list with val, left (treenode), right (treenode)
    // here recursive approach should work
    // just check if root null -> return 0
    // check of depth of root left
    // check of depth of root right
    // return 1 + max (left, right)
    // for each node - check for left & right
    // if child exits it will check till last child
    // at the end it will return 1+ max(left, right)
    //each step while bottom to root it will add each height or depth
    public static int basic_approach(TreeNode root){
        if(root == null){
            return 0;
        }

        int leftDepth = basic_approach(root.left);
        int rightDepth = basic_approach(root.right);

        return 1 + Math.max(leftDepth,rightDepth);
    }
}
