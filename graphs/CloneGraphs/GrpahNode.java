import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class GrpahNode{
  int val;
  List<GrpahNode> neighbors;

  public GrpahNode(){
      val = 0;
      neighbors= new ArrayList<>();
  }

  public GrpahNode(int val){
      this.val=val;
      neighbors=new ArrayList<>();
  }

  public GrpahNode(int val, ArrayList<GrpahNode> neighbors){
      this.val=val;
      this.neighbors=neighbors;
  }

    @Override
    public String toString() {
        return String.valueOf(val);
    }
}
