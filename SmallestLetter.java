public class SmallestLetter {
    public static char smallestLetter(char[] ch, char target){
        int start =0;
        int end = ch.length -1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(target<ch[mid]){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return ch[start % ch.length];
    }
    public static void main(String[] args) {
        char[] ch = {'a','b','c','p','s','z'};
        char target = 'p';
        char index = smallestLetter(ch,target);
        System.out.println(index);
    }
}
