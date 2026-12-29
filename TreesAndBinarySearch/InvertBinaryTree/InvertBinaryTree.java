public class InvertBinaryTree {

    public static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val){
            this.val=val;
        }

        public TreeNode(int val, TreeNode left, TreeNode right){
            this.val=val;
            this.left=left;
            this.right=right;
        }
    }

    public static void main(String[] args){
    // input
//                  4
//                /   \
//               2     7
//               / \   / \
//              1   3 6   9
     //output
//                  4
//                /   \
//               7     2
//              / \   / \
//             9   6 3   1
    TreeNode root = new TreeNode(4);
    TreeNode sub_child1= new TreeNode(1);
    TreeNode sub_child2= new TreeNode(3);
    TreeNode sub_child3= new TreeNode(6);
    TreeNode sub_child4= new TreeNode(9);

    root.left= new TreeNode(2, sub_child1, sub_child2);
    root.right=new TreeNode(7, sub_child3, sub_child4);

    TreeNode output = basic_approach(root);
    System.out.println(output.val);
    System.out.println(output.left.val + " : "+output.right.val);
    System.out.println(output.left.left.val + " : "+output.left.right.val + " : "+ output.right.left.val +" : "+output.right.right.val);
    }

    //logic (Recursive DFS)
    // check if element is null then return null
    //swap left and right child (here only ref and not the value)
    //invert left subtree
    //invert right subtree
    //return root
    public static TreeNode basic_approach(TreeNode root){

     if(root == null){
         return null;
     }
     TreeNode temp = root.left;
     root.left=root.right;   // here right swap to left
     root.right=temp;        // left ref to right

     //invert left subtree (ask child to do same)
     basic_approach(root.left);
     basic_approach(root.right);

     return root;
    }
}
