class Solution {
public:
    double myPow(double x, int t) {
      if(x ==0 ) return 0;
      
      long n = t;
      double xPown = pow(abs(x), abs(n));

      if(n < 0) {
        xPown = 1.0/xPown;
      }

      if(x < 0 && abs(n)%2) return -xPown;

      return xPown;
    }

    double pow(double x, long n) {
       
       double res = 1;
       double powx = x;
       while(n) {
        if(n&1) {
            res *= powx;
        }
        powx *= powx;
        n >>= 1;
       }

       return res;
    }
};