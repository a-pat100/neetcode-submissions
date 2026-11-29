class Solution {
        public boolean isPalindrome(String s) {
            char[] arr = s.toCharArray();
            int i = -1;
            int j = arr.length;

            while(j > i){
                    i++;
                    j--;
                    while(i < arr.length && !isValid(arr[i])&& j > i){
                        i++;
                    }
                    while(j >= 0 &&  !isValid(arr[j]) && j > i){
                        j--;
                    }
                if(Character.toLowerCase(arr[i]) != Character.toLowerCase(arr[j])){
                    return false;
                }
            }
            return true;
        }

        public boolean isValid(char c){
            if(('a' <= c && c <='z') || ('A'<= c && c <= 'Z') || ('0'<= c && c <='9')) return true;
            return false;
        }


    }