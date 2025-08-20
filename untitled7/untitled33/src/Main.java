import java.util.*;
import java.io.*;
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {

    static Scanner in=new Scanner(System.in);
    static PrintWriter pw=new PrintWriter(new OutputStreamWriter(System.out));

    static long p=(long)1e9+7;
    static long[] w;
    static long[] pre;
    static List<Integer>[] map;
    public static void main(String[] args) {
        int n=nextInt();
        int m=nextInt();
        long a=0L;
        long[] A=new long[n];
        long l=1L;
        for(int i=0;i<n;i++){
            long ai=nextInt();
            A[i]=Math.min(ai,m);
            l=lca(l,Math.min(ai,m));
        }
        long d=0L;
        for(int i=0;i<n;i++){
            d+=l/A[i];
        }
        d=d*m%p;
        long ans=d*f(l,p-2)%p;
        pw.println(ans);
        in.close();
        pw.flush();
        pw.close();
    }
    static long f(long x,long n){
        long i=x;
        long ans=1L;
        while(n>0){
            if((n&1)==1){
                ans*=i;
                ans%=p;
            }
            i=i*i%p;
            n/=2;
        }
        return ans;
    }
    static long lca(long a,long b){
        long ans=a*b;
        long k=a%b;
        while(k>0){
            a=b;
            b=k;
            k=a%b;
        }
        return ans/b;
    }

    static int nextInt(){
        return in.nextInt();
    }
    static String next(){
        return in.next();
    }
}