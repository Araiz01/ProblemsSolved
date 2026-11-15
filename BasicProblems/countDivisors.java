public class countDivisors {

    /*
    * Logic:
    * ------
    * If any number is less than or equal to zero we don't operate on it.
    * We will only search until the square root
    * We will search in pairs say num=35, i=1 then 1*35 = 35
    * we count both the divisors together and take it as count += 2
    * However, in cases wherein say num=4 i=2 then 2*2 = 4
    * We can't take count += 2 since 2 can't be counted twice hence we add that condition
    * wherein if the quotient is same as i we count += 1
    * */

    public static int doCountDivisors(int num){
        if(num<=0) throw new IllegalArgumentException("Not Allowed!");
        int count = 0;
        int root = (int) Math.sqrt(num);

        for(int i=1; i<=root; i++){
            if(num%i == 0){
                if(num/i == i) count+=1;
                else count += 2;
            }
        }

        return count;
    }
    public static void main(String[] args) {
        System.out.println((int)Math.sqrt(4));
    }
}

