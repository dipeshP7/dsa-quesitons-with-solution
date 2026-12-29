mport java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;



public class BinaryTreeLevelOrderTravasal {

   public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val){
            this.val= val;
        }
    }

    public static void main(String[] args){
        //input
//                    1
//                  /   \
//                 2     3
//                / \   / \
//               4   5 6   7

//output
//[1,2,3,4,5,6,7]
     TreeNode root = new TreeNode(1);
     root.left=new TreeNode(2);
     root.right=new TreeNode(3);

        root.left.left=new TreeNode(4);
        root.left.right=new TreeNode(5);

        root.right.left=new TreeNode(6);
        root.right.right=new TreeNode(7);

        List<List<Integer>> outuptList = levelOrder(root);
        System.out.println(outuptList.toString());

    }

    // for levels use List<List<Integer>>
    //
   public static List<List<Integer>> levelOrder(TreeNode root){
       List<List<Integer>> result = new ArrayList<>();

       if (root == null) {
           return result;
       }

       Queue<TreeNode> queue = new LinkedList<>();

       queue.offer(root);
       while(!queue.isEmpty()){
           int levelSize = queue.size();
           System.out.println("level size"+levelSize);
           List<Integer> currentLevel = new ArrayList<>();
           for (int i = 0; i < levelSize; i++) {

               TreeNode node = queue.poll();
               currentLevel.add(node.val);

               if (node.left != null) {
                   queue.offer(node.left);
               }

               if (node.right != null) {
                   queue.offer(node.right);
               }
           }
           result.add(currentLevel);
       }
       return result;
   }
}
