class Solution {
    public boolean isValidSudoku(char[][] board) {

        //rowise checking
        for(int i = 0 ; i < 9 ; i++){
            boolean[] presence = new boolean[9];
            for(int j = 0 ; j < 9 ; j++){
                    char c = board[i][j];
                 if(c == '.'){
                    continue;
                 }
                 else{
                    if(presence[(int) c - 49]){
                       return false; 
                    }
                    presence[(int) c - 49] = true;
                 }
            }
        }
        //columnwise checking
        for(int i = 0 ; i < 9 ; i++){
            boolean[] presence = new boolean[9];
            for(int j = 0 ; j < 9 ; j++){
                    char c = board[j][i];
                 if(c == '.'){
                    continue;
                 }
                 else{
                    if(presence[(int) c - 49]){
                       return false; 
                    }
                    presence[(int) c - 49] = true;
                 }
            }
        }

        //zonewis
        for(int i = 0 ; i < 9 ; i+=3){
            for(int j = 0 ; j < 9 ; j+=3){
                boolean[] presence = new boolean[9];
                for(int n = i; n < i+3; n++){
                    for(int m = j; m < j+3 ; m++){
                        char c = board[n][m];
                        if(c == '.'){
                         continue;
                        }
                    else{
                        if(presence[(int) c - 49]){
                        return false; 
                        }
                    presence[(int) c - 49] = true;
                 }}
                }
            }
        }
        



        return true;
        
        




    }

    
    
}
