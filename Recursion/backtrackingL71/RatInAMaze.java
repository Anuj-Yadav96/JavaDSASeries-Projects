package Recursion.backtrackingL71;

import java.util.ArrayList;
import java.util.Collections;

public class RatInAMaze {

    static boolean isSafeToMove(int newX,int newY, int n,int[][] maze,boolean[][] visited){
         // OUT OF BOUND CHECK
        if(newX<0 || newX>=n || newY<0 || newY>=n){
            return false; // matalab safe nhi hai
        }
        //  AGAR BLOCKED CELL ME JA RHE HAI TO
        else if(maze[newX][newY]==0){
            return false;
        }

        //  AGAR ALREADY VISITED HAI TO
        else if(visited[newX][newY]==true){
            return false;
        }
        else
            return true;


    }
    static void solve(int[][] maze,int srcX,int srcY,int destX,int destY,boolean[][] visited,ArrayList<String> ans,String path){

        // base case
        if(srcX==destX && srcY==destY){
            // iska mtalab path ready hai ans me store karo return kr jao
            ans.add(path);
            return;
        }


        visited[srcX][srcY]=true;
        int n= maze.length;
        // ab i have 4 movements
        // up
        int newX= srcX-1;  // meri nayi row index kya banegi up jane par
        int newY= srcY;    // meri nayi colum index kya banegi up jane pr
        if(isSafeToMove(newX,newY,n,maze,visited)){
            // toh baki recursion sambhal lega
            solve(maze,newX,newY,destX,destY,visited,ans,path+"U");
        }
        // down
        newX=srcX+1;
        newY=srcY;
        if(isSafeToMove(newX,newY,n,maze,visited)){
            // toh baki recursion sambhal lega
            solve(maze,newX,newY,destX,destY,visited,ans,path+"D");
        }
        // left
        newX=srcX;
        newY=srcY-1;
        if(isSafeToMove(newX,newY,n,maze,visited)){
            // toh baki recursion sambhal lega
            solve(maze,newX,newY,destX,destY,visited,ans,path+"L");
        }

        // right
        newX=srcX;
        newY=srcY+1;
        if(isSafeToMove(newX,newY,n,maze,visited)){
            // toh baki recursion sambhal lega
            solve(maze,newX,newY,destX,destY,visited,ans,path+"R");
        }

        // qki maine charo direction try kar li
        // and ab mujhe mujhe wapas return karna hai
        // to mujhe ab undo wala step karna padega
        // undo wala step--> backtracking hai
        visited[srcX][srcY] =false;
        // ye mai baar baar bhul jata hun ye yaad rakhna hai




    }

    static ArrayList<String> ratInMaze(int[][] maze){
        int n=maze.length;
        int srcX=0; // X matlab row wali location
        int srcY=0;  // Y matlab colum wali location
        int destX=n-1;
        int destY=n-1;
        ArrayList<String> ans=new ArrayList<>();
        String path="";

        boolean[][] visited=new boolean[n][n];

        //if  src location celll is a blocked cell or dest cell is a blockd cell
        if(maze[0][0]==0 || maze[n-1][n-1]==0){
            return ans; // khali cell return karega qki start ya end ka rule follow nhi kiya
        }
        solve(maze,srcX,srcY,destX,destY,visited,ans,path);
        Collections.sort(ans);
        return ans;
    }
    public static void main(String[] args) {

        int[][] maze = {
                {1, 0, 0, 0},
                {1, 1, 0, 1},
                {1, 1, 0, 0},
                {0, 1, 1, 1}
        };

        ArrayList<String> result = ratInMaze(maze);

        System.out.println(result);
    }
}
