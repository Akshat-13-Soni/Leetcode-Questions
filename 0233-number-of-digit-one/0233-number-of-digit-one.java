class Solution {
    public int countDigitOne(int n) {
        if(n<1){
            return 0;
        }
        int countOnes=0;
        for(int p=1; p<=n; p*=10){              //*=10 because the pattern of getting one repeats after every 10 numbers
            long high = n/(p*10);               //digits to left of mid
            long mid = (n/p)%10;                //digit at this position 
            long low = n%p;                     //digits to right of mid

            if(mid==0){
                countOnes+=high*p;      //high denotes the no. of 0-9(10 no.) cycles completed so far fo if 345 that means 0-99, 100-199, 200-299 is completed so 3*p if for tens place case 3*10=20 ones..
            }
            else if(mid==1){
                countOnes+=(high*p)+low+1;
            }
            else{
                countOnes+=(high+1)*p;
            }
        }
        return countOnes;
    }
}