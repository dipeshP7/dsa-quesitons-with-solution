public class LowestCommonAncestor {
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
//                 10
//                /  \
//               5    15
//              / \   / \
//             2   7 12 20
//                / \
//               6   8

     //find LCA of 6 and 8
     //output  = 7  :  -> 6 < 7 > 8
     TreeNode root = new TreeNode(10);
     root.left=new TreeNode(5);
     root.left.left=new TreeNode(2);
     root.left.right=new TreeNode(7);

     root.left.right.left = new TreeNode(6);
     root.left.right.right = new TreeNode(8);

     root.right=new TreeNode(15);
     root.right.left=new TreeNode(12);
     root.right.right=new TreeNode(20);

     TreeNode inputP = new TreeNode(6);
     TreeNode inputQ = new TreeNode(8);

     TreeNode outputNode = findLowestCommonAncestor(root, inputP, inputQ );
     System.out.println("LCA is "+ outputNode.val);
    }

    //logic
    //if left and right null then LCA = root
    //if both are smaller then move to left of root
    //if both are greater then move to right of root
    // check if left < current < right
    public static TreeNode findLowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q){

       while(root != null){
           //if both nodes are smaller
           if(p.val < root.val && q.val < root.val){
               root=root.left;
           }

           //if both are greater
           if(p.val > root.val && q.val > root.val){
               root=root.right;
           }

           //now check if left < current < right
           // if match return current : root here
           if(p.val < root.val && root.val < q.val){
               return root;
           }
       }
       return null;
    }

}
