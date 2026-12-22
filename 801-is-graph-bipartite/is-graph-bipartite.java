class Solution {
    public boolean isBipartite(int[][] graph) {
        int n=graph.length,m=graph[0].length;
        int []color=new int[n];
        Arrays.fill(color,-1);

        int []vis=new int[n];

        Queue<Integer> q = new LinkedList<>();

        for(int i=0;i<n;i++){
            if(vis[i]==0){
                vis[i]=1;
                color[i]=0;
                q.add(i);
                 while(!q.isEmpty()){
            int num=q.peek();
            q.remove();

            for(int arr:graph[num]){
                if(vis[arr]==0){
                    color[arr]=1-color[num];
                    vis[arr]=1;
                    q.add(arr);
                }
                else if(vis[arr]==1 && color[arr]==color[num]){
                        return false;
                }
            }
        }
            }
        }
       
        return true;
    }
}