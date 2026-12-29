public class DiameterofBinaryTree {

    public static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val){
            this.val=val;
        }
    }

    private static int diameter = 0;

    public static void main(String[] args){
        //input
//                 1
//                / \
//               2   3
//              / \
//             4   5
//                /
//               6

        //output - 4 → 2 → 5 → 6
        TreeNode root = new TreeNode(1);
        root.right=new TreeNode(3);

        root.left=new TreeNode(2);
        root.left.left= new TreeNode(4);
        root.left.right=new TreeNode(5);
        root.left.right.right=new TreeNode(6);

        int longestLength = solution_basic_approach(root);
        System.out.println("logesth length : "+ longestLength);

    }

    //logic
    // calculate the height of every node
    // height(left) + height(right)
    public static int solution_basic_approach(TreeNode root){
      height(root);
       return diameter;
    }

    public static int height(TreeNode node){
        if(node == null){
            return 0;
        }

        int leftHeight = height(node.left);
        int rightHeight = height(node.right);

        //longesht path
        int currentDiameter = leftHeight + rightHeight;
        diameter = Math.max(diameter, currentDiameter);
        return 1+ Math.max(leftHeight, rightHeight);
    }
}
