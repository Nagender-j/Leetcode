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
        if(n == 0) return 1;
        if(n == 1) return x;
        double p = pow(x, n/2);
        if(n %2 == 0) {
            return p*p;
        }

        return x*p*p;
    }
};