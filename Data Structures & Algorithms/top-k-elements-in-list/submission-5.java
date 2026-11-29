class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Pair[] pairs = new Pair[2001];
        int[] ans = new int[k];
        for(int i = 0 ; i < 2001; i++){
            pairs[i] = new Pair();
            pairs[i].number = i-1000;
        }
        for(int i = 0 ; i < nums.length; i++){
            pairs[nums[i]+1000].freq++;
        }
        Comparator<Pair> com = new Comparator<Pair>(){
            @Override
            public int compare(Pair p1, Pair p2){
                return Integer.compare(p1.freq,p2.freq);
            }
        };
        Arrays.sort(pairs,com);
        int mark = 0;
        for(Pair pair:Arrays.copyOfRange(pairs, 2000-k+1, 2001)){
            ans[mark++] = pair.number;
        }
        return ans;
    }

    class Pair{
        int freq;
        int number;
    }
}
