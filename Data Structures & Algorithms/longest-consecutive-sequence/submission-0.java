class Solution {
        public static int longestConsecutive(int[] nums) {
            HashSet<Integer> set = new HashSet<>();
            for(int num:nums){
                set.add(num);
            }
            int max = 0;
            for(int num:nums){
                if(!set.contains(num)){continue;}
                int small = num;
                int large = num;
                while(true) {
                    if (set.contains(small - 1)) {
                        set.remove(small - 1);small--;
                    }else{
                        break;
                    }
                }
                while(true) {
                    if (set.contains(large + 1)) {
                        set.remove(large + 1);large++;
                    }else{
                        break;
                    }
                }
                max = Math.max(max,large-small+1);
            }
            return max;

        }
    }