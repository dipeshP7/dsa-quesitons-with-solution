import java.util.LinkedList;
import java.util.Queue;



public class SerializeAndDeserializeTree {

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
//                 1
//                / \
//               2   3
//              / \
//             4   5
        //output
        //after serilization - 1,2,4,null,null,5,null,null,3,null,null
        //after deserialization
//                 1
//                / \
//               2   3
//              / \
//             4   5

        TreeNode root = new TreeNode(1);
        root.left= new TreeNode(2);
        root.left.left=new TreeNode(4);
        root.left.right=new TreeNode(5);

        root.right=new TreeNode(3);
        String output_1 = serialize(root);
        System.out.println("ouput 1 : "+ output_1);

        TreeNode node = deserialize(output_1);
        System.out.print(node.val+",");
        System.out.print(node.left.val + ", "+ node.left.left.val + ", "+node.left.right.val);
    }

    public static String serialize(TreeNode root){
        StringBuilder sb = new StringBuilder();

       serializeHelper(root, sb);

        return sb.toString();
    }

    public static void serializeHelper(TreeNode root, StringBuilder sb){
        if(root == null){
            sb.append("null,");
            return;
        }

        sb.append(root.val).append(",");
        System.out.println(sb.toString());

        System.out.println("Left :  serializeHelper("+root.left+")");
        //check for left child
        serializeHelper(root.left, sb);

        System.out.println("Right :  serializeHelper("+root.right+") ");
        //check for right child
        serializeHelper(root.right, sb);

    }

    public static TreeNode deserialize(String sb) {

        String[] values = sb.split(",");
        Queue<String> queue = new LinkedList<>();
        for(String value : values){
            queue.offer(value);
        }
        return deserializeHelper(queue);
    }


    public static TreeNode deserializeHelper(Queue<String> queue){
        String value = queue.poll();
        if(value.equals("null")){
            return  null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(value));
        node.left = deserializeHelper(queue);
        node.right= deserializeHelper(queue);
        return  node;
    }
}
