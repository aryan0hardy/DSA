class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m=image.length;
        int n=image[0].length;
        
        Queue<int[]>q=new LinkedList<>();
        int old=image[sr][sc];
        if(old==color)return image;
        
        q.offer(new int[]{sr,sc});
        image[sr][sc]=color;

        int [][]dir={{1,0},{0,1},{-1,0},{0,-1}};

        while(!q.isEmpty() ){
            int size=q.size();
            int[] curr=q.poll();
            int r=curr[0];
            int c=curr[1];
            for(int []d:dir){
                int nr=r+d[0];
                int nc=c+d[1];
                if(  nr>=0 && nc>=0 && nr<m && nc<n && image[nr][nc]==old){
                    image[nr][nc]=color;
                    q.offer(new int[]{nr,nc});
                }
            }
        }
        return image;


    }
}