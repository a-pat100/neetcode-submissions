class Solution {

    class Point{
        int x;
        int y;
        double dis;

        Point(int x, int y){
            this.x = x;
            this.y = y;
            this.dis = Math.pow(x*x + y*y,0.5);
        }
    }

    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Point> queue = new PriorityQueue<Point>((a,b)-> Double.compare(b.dis,a.dis));
        int[][] ans = new int[k][2];
        for(int[] point:points){
            Point pt = new Point(point[0],point[1]);
            if(queue.size() == k){
                 if(pt.dis > queue.peek().dis) continue;
            }
            queue.offer(pt);
            if(queue.size() > k){
                queue.poll();
            }
        }
        int i = 0;
        for(Point pt:queue){
            ans[i][0] = pt.x;
            ans[i++][1] = pt.y;
        }
        return ans;
        
    }
}
