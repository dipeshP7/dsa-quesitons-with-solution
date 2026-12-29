import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CloneGraphs {
    static Map<GrpahNode, GrpahNode> map = new HashMap<>();

    public static void main(String[] args){
     //input
     //  1 ----- 2
     //  |       |
     //  |       |
     //  4 ----- 3

        GrpahNode node1 = new GrpahNode(1);
        GrpahNode node2 = new GrpahNode(2);
        GrpahNode node3 = new GrpahNode(3);
        GrpahNode node4 = new GrpahNode(4);

        node1.neighbors.add(node2);
        node1.neighbors.add(node4);

        node2.neighbors.add(node1);
        node2.neighbors.add(node3);

        node3.neighbors.add(node2);
        node3.neighbors.add(node4);

        node4.neighbors.add(node1);
        node4.neighbors.add(node3);

        GrpahNode outputNode = basic_approach(node1);
        System.out.println(outputNode.val + " : "+ outputNode.neighbors);
        System.out.println(outputNode.neighbors.get(0) + " : "+ outputNode.neighbors.get(0).neighbors);
        System.out.println(outputNode.neighbors.get(0).neighbors.get(1) + " : "+ outputNode.neighbors.get(0).neighbors.get(1).neighbors);
        System.out.println(outputNode.neighbors.get(0).neighbors.get(1).neighbors.get(1) + " : "+ outputNode.neighbors.get(0).neighbors.get(1).neighbors.get(1).neighbors);



       // System.out.println(outputNode.neighbors.get(0).val + " : "+ outputNode.neighbors.get(0).toString());
    }

    //logic
    //need to create hashmap to store each value
    public static GrpahNode basic_approach(GrpahNode node){
        //check for empty
        if(node == null){
            return null;
        }
        return dfs(node);
    }

    public static GrpahNode dfs(GrpahNode node){
        //already cloned
        if(map.containsKey(node)){
            return map.get(node);
        }
        //create clone
        GrpahNode clone  = new GrpahNode(node.val);
        //store immedality
        map.put(node, clone);
        //clone every neighbour
        for(GrpahNode neighbor: node.neighbors){
            clone.neighbors.add(dfs(neighbor));
        }
        return clone;
    }


}
