package Subset;

import java.util.ArrayList;

public class DiceProblem {
    public static void main(String[] args) {
        diceProblem(" ", 4);
        System.out.println(diceProblem2("", 4));
    }
    public static void diceProblem(String p, int target){
        if(target == 0){
            System.out.println(p);
            return;
        }
        for(int i =1; i<=6 && i<=target ; i++){
            diceProblem(p+i, target-i);
        }
    }
    public static ArrayList<String> diceProblem2(String p, int target){
        if(target == 0){
           ArrayList<String> list = new ArrayList<>();
           list.add(p); 
           return list;
        }
        ArrayList<String> ans = new ArrayList<>();
        for(int i=1; i<=6 && i<=target ; i++){
            ans.addAll(diceProblem2(p+i, target-i));
        }
        return ans;
    }
}
