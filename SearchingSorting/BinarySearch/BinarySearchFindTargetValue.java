public class BinarySearchFindTargetValue {

    public static void main(String[] args){
     //input int[] arr = {2, 5 ,8 ,12, 16, 23, 38}
     //input target n = 16
     //output -> 4 (index)

     int[] input_arr = new int[]{2, 5 ,8 ,12, 16, 23, 38};
     int target = 16;
     int result = BinarySearchFindTargetValue.basic_approach(input_arr, target);
     System.out.println("target index : "+ result);
    }

    //logic
    // two pointer left & right
    //loop like left < = right (start from left to right)
    //for binary search we need mid
    //here we can use mid = left + right /2
    // binary logic check if target == mid then return mid
    // if target is aless then mid then shift right to mid -1
    // if target is greater then mid then shift left to mid+1
    //repeat
    public static int basic_approach(int[] input_arr, int target){
      int left = 0;
      int right = input_arr.length-1;
      System.out.println("length : "+ right);

      while(left <= right){
          int mid = left + (right - left)/2;
          if(input_arr[mid] == target){

             return mid;
          }

          if(target <= input_arr[mid]){
              right = mid -1;
          }else{
              left= left+1;
          }
      }
      return -1;
    }
}
