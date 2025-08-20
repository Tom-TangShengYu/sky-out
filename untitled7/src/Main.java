import java.util.*;
import java.io.*;
public class Main {
    static PrintWriter pw=new PrintWriter(new OutputStreamWriter(System.out));
    static Scanner in=new Scanner(System.in);
    public static void main(String[] args){
        int[]cnt=new int[200005];
        int T=nextInt();
        while(T-->0){
            int n=nextInt();
            List<Integer>[] map=new List[n+1];
            for(int i=1;i<=n;i++)map[i]=new ArrayList<>();
            for(int i=1;i<n;i++){
                int u,v;
                u=nextInt();
                v=nextInt();
                map[u].add(v);
                map[v].add(u);
            }
            LinkedList<Integer> query=new LinkedList<>();
            int[] step=new int[n+1];
            boolean[] vis=new boolean[n+1];
            Arrays.fill(step,Integer.MAX_VALUE);
            for(int i=1;i<=n;i++){
                if(map[i].size()==1){
                    query.offer(i);
                    vis[i]=true;
                    step[i]=0;
                }
            }
            while(!query.isEmpty()){
                int p=query.poll();
                for(int v:map[p]){
                    step[v]=Math.min(step[p]+1,step[v]);
                    if(!vis[v]) {
                        query.offer(v);
                        vis[v]=true;
                    }
                }
            }
            int max=0;
            for(int i=1;i<=n;i++){
                if(step[i]>max)max=step[i];
            }
            List<Integer> ans=new ArrayList<>();
            for(int i=1;i<=n;i++){
                if(step[i]==max){
                    ans.add(i);
                }
            }
            pw.println(ans.size());
            for(int i:ans){
                pw.printf("%d ",i);
            }
            pw.println();
        }
        in.close();
        pw.flush();
        pw.close();
    }
    static int nextInt(){
        return in.nextInt();
    }
    static String next(){
        return in.next();
    }
    static long nextLong(){
        return in.nextLong();
    }
}