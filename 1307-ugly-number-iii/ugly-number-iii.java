class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long  ac = lcm(a ,c);
        long bc = lcm(b, c);
        long abc = lcm(a , bc);
        int  low = 1;  
        int  high = Integer.MAX_VALUE;   
        while( low < high ){
           long   mid = low + (high - low)/2;
           long count = (mid / a)+(mid /b)+(mid/c)- (mid / ab)- (mid /ac)-(mid / bc)+ (mid /abc);
           if(count < n){
            low = (int)mid + 1;
           }
           else{
             high = (int)mid ;

           }
          
        }   
         return low ;
    }
    private long gcd (long x , long y ){
        while(y != 0 ){
            long temp = y ;
            y = x % y;
            x = temp ;
        }
        return x;

    }
    private  long lcm (long  x , long  y ){
        return (x/gcd(x,y)) * y;
    }
}