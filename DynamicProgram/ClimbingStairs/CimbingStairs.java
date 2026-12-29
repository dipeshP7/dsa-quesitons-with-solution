package com.example.demo.problems.DynamicProgram.ClimbingStairs;

public class CimbingStairs {

    public static void main(String[] args){
    //inputt = n = 4
    //output = 5
    //here step can be climb at time 1 , or 2
    // so idealy like for 1 step -> 1
    // so for 2 step like -> 1+1 = 2, 2 step directly  so two ways
    //eg, -
    int n = 4;
    int output = CimbingStairs.basic_solution(4);
    System.out.println("output of basic solution using fibonancy : "+ output);

    int output2 = basic_solution(n);
    System.out.println("output of dp solution : "+ output2);
    }

    //logic
    // first we need to check how many ways to climb for stair 1 and 2
    //like for 1 stair only one way t.e 1 step at time
    //for 2 stair , one way is climb 1 step 2 times, or 2 step at one time so 2 ways
    // now other than this just we need to get there n -1 + n-2 ways
    // because at time only 1 step or 2 step
    public static int basic_solution(int n){

        if(n == 1){
            return 1;
        }
        if(n == 2){
            return 2;
        }

        return basic_solution(n -1) + basic_solution(n-2);
    }

    //logic
    // here we store each step ways
    //like for 1 , 2 staire just save 1, 2
    //rest we will cucluate from bottom
    // so if n =5 then from culculate from stair 1, stair 2, ..3 ..4.. 5
    // at the end sum
    public static int dynamic_appraoch(int n){

        if(n <= 2){
            return n;
        }

        int[] dplist=new int[n+1];
        dplist[1]=1;
        dplist[2]=2;

        for(int i=3; i <=n; i++){
            dplist[i]=dplist[i-1]+dplist[i-2];
            //here for
            //if i =3 = dp[3-1]+dp[3-2] =  dp[2]+dp[1] = 2+1 = 3
            //if i =4 = dp[4-1]+dp[4-2] =  dp[3]+dp[2] = 3+2 = 5
            //if i =5 = dp[5-1]+dp[5-2] =  dp[4]+dp[3] = 5+3 = 8
            // .... till n
        }

        return dplist[n];
    }
}
