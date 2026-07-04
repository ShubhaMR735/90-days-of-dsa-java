public class RichestCustomerWealth {

    public static int maximumWealth(int[][] accounts) {

        int ans = 0;

        for (int person = 0; person < accounts.length; person++) {

            int sum = 0;

            for (int account = 0; account < accounts[person].length; account++) {
                sum += accounts[person][account];
            }

            if (sum > ans) {
                ans = sum;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[][] accounts = {
            {1, 2, 3},
            {3, 2, 1},
            {4, 2, 1}
        };

        int result = maximumWealth(accounts);

        System.out.println("Maximum Wealth = " + result);
    }
}