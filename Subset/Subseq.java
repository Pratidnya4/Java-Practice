package Subset;

import java.util.ArrayList;

public class Subseq {
    public static void main(String[] args) {
        subSeq(" ", "abc");
        System.out.println(subSeq2("", "abc"));
    }
    public static void subSeq(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        subSeq(p, up.substring(1));
        subSeq(p+ch, up.substring(1));
    }
    public static ArrayList<String> subSeq2(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> left = subSeq2(p+ch, up.substring(1));
        ArrayList<String> right = subSeq2(p, up.substring(1));
        left.addAll(right);
        return left;
    }
}
