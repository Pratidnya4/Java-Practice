package Recursion;

import java.util.Arrays;

public class Maze {
    public static void main(String[] args) {
        boolean[][] maze = {
            {true,true,true},
            {true,true,true},
            {true,true,true},
            // {true,false,true}
        };
        int[][] path = new int[maze.length][maze[0].length];
        // pathRestriction("", maze, 0, 0);
        // findAllPath("", maze, 0, 0);
        allPathPrint("", 0, 0, maze, path, 0);
    }
    public static void pathRestriction(String p, boolean[][] maze, int r, int c){
        if(r==maze.length-1 && c==maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(!maze[r][c]){
            return;
        }
        if(r<maze.length-1){
            pathRestriction(p+'D', maze, r+1, c);
        }
        if(c<maze[0].length-1){
            pathRestriction(p+'R', maze, r, c+1);
        }
    }
    public static void findAllPath(String p, boolean[][] maze, int r, int c){
        if(r==maze.length-1 && c==maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(!maze[r][c]){
            return;
        }
        maze[r][c] = false;

        if(r<maze.length-1){
            findAllPath(p+'D', maze, r+1, c);
        }
        if(c<maze[0].length-1){
            findAllPath(p+'R', maze, r, c+1);
        }
        if(r>0){
            findAllPath(p+'U', maze, r-1, c);
        }
        if(c>0){
            findAllPath(p+'L', maze, r, c-1);
        }
        maze[r][c] = true;
    }

    public static void allPathPrint(String p, int r, int c, boolean[][] maze, int[][] path, int steps){
        if(r==maze.length-1 && c==maze[0].length-1){
            path[r][c] = steps;
            for(int[] arr : path){
                System.err.println(Arrays.toString(arr));
            }
            System.out.println(p);
            System.out.println();
            return;
        }
        if(!maze[r][c]){
            return;
        }
        maze[r][c] = false;
        path[r][c] = steps;
        if(r<maze.length-1){
            allPathPrint(p+'D', r+1, c, maze, path, steps+1);
        }
        if(c<maze[0].length-1){
            allPathPrint(p+'R', r, c+1, maze, path, steps+1);
        }
        if(r>0){
            allPathPrint(p+'U', r-1, c, maze, path, steps+1);
        }
        if(c>0){
            allPathPrint(p+'L', r, c-1, maze, path, steps+1);
        }
        maze[r][c] = true;
        path[r][c] = 0;
    }
}
