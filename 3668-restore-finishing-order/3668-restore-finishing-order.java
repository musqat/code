class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int len = friends.length;
        int count = 0;
        int[] arr = new int[len];

        for (int i = 0; i < order.length; i++) {
            int n  = order[i]; // 3 1 2 5 4
            for (int j = 0; j < friends.length; j++) {
                if (n == friends[j]) { // 1 , 3 , 4
                    arr[count] = n;
                    count++;
                }

            }
        }
        return arr;
    }
}