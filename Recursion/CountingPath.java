package Recursion;

import java.util.ArrayList;

public class CountingPath {
    public static void main(String[] args) {
        System.out.println(countingPath(3, 3));
        patternPrint("", 3, 3);
        System.out.println(patternList("", 3, 3));
        System.out.println(diagonalPath("", 3, 3));
    }
    public static int countingPath(int r, int c){
        if(r==1 || c==1){
            return 1;
        }
        int left = countingPath(r-1, c);
        int right = countingPath(r, c-1);
        return left+right;
    }
    public static void patternPrint(String p, int r, int c){
        if(r==1 && c==1){
            System.out.println(p);
            return;
        }
        if(r>1){
            patternPrint(p+'D', r-1, c);
        }
        if(c>1){
            patternPrint(p+'R', r, c-1);
        }
    }
    public static ArrayList<String> patternList(String p, int r, int c){
        if(r==1 && c==1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        if(r>1){
            list.addAll(patternList(p+'D', r-1, c));
        }
        if(c>1){
            list.addAll(patternList(p+'R', r, c-1));
        }
        return list;
    }

    public static ArrayList<String> diagonalPath(String p, int r, int c){
        if(r==1 && c==1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        if(r>1){
          list.addAll(diagonalPath(p+'D', r-1, c));
        }
        if(c>1){
            list.addAll(diagonalPath(p+'R', r, c-1));
        }
        if(r>1 && c>1){
            list.addAll(diagonalPath(p+'d', r-1, c-1));
        }
        return list;
    }
}
