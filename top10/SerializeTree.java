package com.example.demo.problems.top10;

import java.util.LinkedList;
import java.util.Queue;

public class SerializeTree {
    private String sbText;

//  Logic
//  We need two operations:
//  Serialize: Convert a binary tree into a String.
//  Deserialize: Convert that String back into the original binary tree.

//input
//      1
//     /\
//    2  3
//   /\
//  n  n
//  (n- null)

// convert to string
// 1,2,3,null, null, null, null
// back to tree
//                 1
//               2   3
//             5   6
//           7

    public static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val){
            this.val=val;
        }
    }
    public static void main(String[] args){
        TreeNode node= new TreeNode(1);
        node.left=new TreeNode(2);
        node.right=new TreeNode(3);
        node.left.left=new TreeNode(5);
        node.left.right=new TreeNode(6);
        node.left.left.left=new TreeNode(7);
        SerializeTree objectTree = new SerializeTree();
        //System.out.println(objectTree.travseral(node));


       // System.out.println(objectTree.levelOrderTravseral(node));
        System.out.println("Input : "+ objectTree.printTreelist(node));
        objectTree.serializeTreeUsingQueue(node);
        objectTree.deserializeTreeUsingQueue(objectTree.sbText);
    }

    //logic to traverse in tree
    //
    public  String travseral(TreeNode node){
        StringBuilder nodeValues = new StringBuilder();
        travseralHelper(node, nodeValues);
        return nodeValues.toString();
    }

    public void travseralHelper(TreeNode node, StringBuilder sb){
        if(node == null){
            sb.append("null,");
            return;
        }
        sb.append(node.val).append(",");
        travseralHelper(node.left, sb);
        travseralHelper(node.right, sb);
    }

    public String levelOrderTravseral(TreeNode node){
        StringBuilder sb = new StringBuilder();
        levelOrderTravseralHelper(node, sb);
        return sb.toString();
    }

    public void levelOrderTravseralHelper(TreeNode node, StringBuilder sb){
        int treeLength = getTreeLength(node);
        System.out.println("tree length "+ treeLength);
        for(int i=1; i <= treeLength; i++ ){
          getTreeLevelElements(node, i, sb);
        }
    }
    public String getTreeLevelElements(TreeNode node, int level, StringBuilder sb){
       if(node == null){
          return sb.toString();
       }
       if(level == 1){
           sb.append(node.val+ ",");
       }else {
           getTreeLevelElements(node.left, level-1, sb);
           getTreeLevelElements(node.right, level-1, sb);
       }
       return sb.toString();
    }

    public int getTreeLength(TreeNode node){
        if(node ==  null){
            return 0;
        }
        int leftHeight = getTreeLength(node.left);
        int rightHeight = getTreeLength(node.right);
        int maxHegith = Math.max(leftHeight, rightHeight);
        return 1+maxHegith;
    }

    //logic
    //use queue -> head-> remove -> tail - add (FiFo)
    //use queue impl -> linkedList
    // put node - in queue (head -> node -> tail)
    // loop till queue is empty
    // poll the queue and store the node
    // check for node is null -> if null -> append to sb as null -> continue
    // if not null then put left and right in queue .(always left in first)
    // at last return sb or print
    public void serializeTreeUsingQueue(TreeNode node){
        if(node == null) System.out.println("Node is Empty");

        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(node);

        while(!queue.isEmpty()){
            TreeNode queueNode= queue.poll();
            if(queueNode == null){
                sb.append("null,");
                continue;
            }
            sb.append(queueNode.val).append(",");
            queue.offer(queueNode.left);
            queue.offer(queueNode.right);

        }
        sbText = sb.toString();
        System.out.println("Serialize Tree "+ sbText);
    }

    //logic
    //use  queue -> head > remove -> tail -> add
    // use queue impl linkedlist
    // string covert to array
    // store arr[0] as root node
    // put arr[0] in queue with offer method
    // make index var with 1
    // loop until queue is empty
    // poll the queue -> store in node
    // if nextIndex of [node] is not null ->
    // put arr[nextIndex] in root.left
    // put root.left in queue
    // add in nextIndex
    // if nextIndex of [node] is not null ->
    // put arr[nextIndex] in root.right
    // put root.right in queue
    // end return or print root

    public void deserializeTreeUsingQueue(String serilizeString){
        if(serilizeString == null || serilizeString.trim().isEmpty()) {
            System.out.println("No data to deserialize");
        }
        String[] values = serilizeString.split(",");
        TreeNode root = new TreeNode(Integer.parseInt(values[0]));

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int index = 1;
        while (!queue.isEmpty()){

            TreeNode parent = queue.poll();

            //left child
            if(!values[index].equals("null")){
                parent.left = new TreeNode(Integer.parseInt(values[index]));
                queue.offer(parent.left);
            }

            //once left set move to next index
            index++;

            //right child
            if(!values[index].equals("null")){
               parent.right = new TreeNode(Integer.parseInt(values[index]));
                queue.offer(parent.right);
            }


            //once right set move to next index
            index++;

        }
        System.out.println("deserialize tree  "+ printTreelist(root));

    }

    public String printTreelist(TreeNode node){
        return travseral(node);
    }




}
