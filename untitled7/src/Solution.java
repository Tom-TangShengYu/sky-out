//import java.util.*;
//class Solution {
//    //dfn从1~n
//    static int[]dfn;
//    static int[]size;
//    static int[]xorSum;
//    //a以原始下标作为索引，其余均为dfn序作为索引
//    static int[]a;
//
//    static List<Integer>[] map;
//    static int cnt;
//    public int minimumScore(int[] nums, int[][] edges) {
//        int n=edges.length+1;
//        a=nums;
//        cnt=0;
//        dfn=new int[n];
//        xorSum=new int[n+1];
//        size=new int[n+1];
//        map=new List[n];
//        for(int i=0;i<n;i++)map[i]=new ArrayList<>();
//        for(int[] i:edges){
//            int u=i[0],v=i[1];
//            map[u].add(v);
//            map[v].add(u);
//        }
//        dfs(0,-1);
//        //n-1条边，编号为2~n
//        //将dfn序列下放给边
//        int ans=Integer.MAX_VALUE;
//        int[] b=new int[3];
//        //枚删除的边
//        for(int i=2;i<=n;i++){
//            for(int j=i+1;j<=n;j++){
//                b[0]=xorSum[1];
//                b[1]=xorSum[i];
//                b[2]=xorSum[j];
//                //j为i子树
//                if(j<i+size[i]){
//                    b[0]^=b[1];
//                    b[1]^=b[2];
//                }else{
//                    b[0]^=b[1]^b[2];
//                }
//                Arrays.sort(b);
//                ans=Math.min(ans,b[2]-b[0]);
//                if(ans==0)return 0;
//            }
//        }
//        return ans;
//    }
//   static void dfs(int u,int fa){
//        dfn[u]=++cnt;
//        int i=dfn[u];
//        size[i]=1;
//        xorSum[i]=a[u];
//        for(int v:map[u]){
//            if(v==fa)continue;
//            dfs(v,u);
//            int j=dfn[v];
//            size[i]+=size[j];
//            xorSum[i]^=xorSum[j];
//        }
//    }
//}