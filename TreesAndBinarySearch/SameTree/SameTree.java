public class SameTree {

    public static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val){
            this.val= val;
        }
    }

    public static void main(String[] args){
      TreeNode object1= new TreeNode(1);
      TreeNode object2= new TreeNode(1);

      object1.left=new TreeNode(2);
      object1.right=new TreeNode(3);

        object2.left=new TreeNode(2);
        object2.right=new TreeNode(3);

      System.out.println("is Same tree : "+ basic_approach(object1,object2));
    }

    //logic
    // campare tree1 and tree2
    // are both null ? yes - true
    // no-> is one null ? yes -> false
    // values equal -> no - false
    // campare left sub tree and compare right sub tree
    public static boolean basic_approach(TreeNode object1, TreeNode object2){

        //check both node are null
        if(object1 == null && object2 == null){
            return true;
        }
        //case 2 one node is null
        if(object1 == null || object2 == null){
            return false;
        }

        //case 3 : value check
        if(object1.val != object2.val){
            return false;
        }

        //compare left subtree and right sub tree
       return basic_approach(object1.left, object2.left) && basic_approach(object2.right, object2.right);
    }
}
