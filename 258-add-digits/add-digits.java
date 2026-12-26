class Solution {
    public int addDigits(int num) {
        if(num<=9){
            return num;
        }
        int sum = check(num);
        return addDigits(sum);
    }
    public static int check(int num){
        if(num == 0)    return 0;
        int sum = num%10;
        return sum + check(num/10);
    }
}