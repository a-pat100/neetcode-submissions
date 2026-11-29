class Solution {
        public int maxArea(int[] h) {
            //non decresing squence of pair(height,index) from right

            Stack<Pair> leftPair = new Stack<>();
            for(int i = 0; i < h.length ; i++){
                if(leftPair.isEmpty()){
                    leftPair.push(new Pair(h[i],i));
                    continue;
                }
                if(h[i] <= leftPair.peek().h){
                    continue;
                }
                else {
                    leftPair.push(new Pair(h[i],i));
                }
            }
            //non-descreasing sequence of pair(height,index) from left

            Pair lastMaxFromRight = null;
            int ans = 0;
            for(int i = h.length-1; i >= 0 ; i--){
                if(lastMaxFromRight == null || h[i] > lastMaxFromRight.h){
                    lastMaxFromRight = new Pair(h[i],i);
                    ans = Math.max(ans,compareWithStack(lastMaxFromRight,leftPair.toArray(new Pair[0]),h ));
                }
            }
            return ans;
        }

        public int compareWithStack(Pair p, Pair[] arr, int[] h){
            int ans = 0;
            for(Pair pp:arr){
                ans = Math.max(ans,area(h,p.index,pp.index));
            }
            return ans;
        }

        public class Pair{
            int h;
            int index;

            public Pair(int h, int index){
                this.h = h;
                this.index = index;
            }

        }

        public int area(int[] h, int i, int j) {
            return Math.abs(i-j)*Math.min(h[i],h[j]);
        }

    }