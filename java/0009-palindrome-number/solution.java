class Solution {
    public boolean isPalindrome(int x) {
        int a = x;
        x = Math.abs(x);
        int num = Math.abs(x);
        int rev = 0;
        while(num != 0){
            int temp = num % 10;
            rev = rev * 10 + temp;
            num /= 10;
        }
        return a==rev;

    }
}
