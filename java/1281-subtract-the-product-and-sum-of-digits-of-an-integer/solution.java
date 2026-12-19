class Solution {
    public int subtractProductAndSum(int n) {
        int add = 0;
        int mul = 1;
        while(n != 0){
            int temp = n%10;
            add += temp;
            mul *= temp;
            n /= 10;
        }
        int result = mul - add;
        return result;
    }
}
