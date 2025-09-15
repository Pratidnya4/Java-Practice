public class RichestCustomerWealth {
    public static void main(String[] args) {
        int accounts[][] = {
            {2,8,7},
            {7,1,3},
            {1,9,5}
        };
        System.out.println(richestCustomer(accounts));
    }
    public static int richestCustomer(int accounts[][]){
        int ans = Integer.MIN_VALUE;
        for(int person = 0; person<accounts.length; person++){
            int sum = 0;
            for(int acc = 0; acc<accounts[person].length; acc++){
              sum = sum + accounts[person][acc];
            }
            if(sum>ans){
                ans = sum;
            }
        }
       return ans;
    }
}
