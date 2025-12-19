import java.math.BigInteger;
import java.util.*;
class tcs11
{
       public static BigInteger fact(int number){
              BigInteger res = BigInteger.ONE;
              for(int i = number ; i>0;i--){
                     res = res.multiply(BigInteger.valueOf(i));
               
              }
                       return res;
            }
       public static void main(String[] args)
     {
           Scanner sc=new Scanner(System.in);
           int n=sc.nextInt();
           BigInteger res=fact(n-1);
           System.out.println(res.multiply(BigInteger.valueOf(2)));    
     }

                     }
