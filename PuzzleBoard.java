import java.util.*;

public class PuzzleBoard {

    int size;
    int[][] board;
    int ex, ey;

    public PuzzleBoard(int mode){

        if(mode == 1) size = 3;        
        else if(mode == 2) size = 4;  
        else if(mode == 3) size = 5;   
        else size = 3;

        board = new int[size][size];

        init();
        shuffle();
    }

    void init(){

        int n = 1;

        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){

                if(i == size - 1 && j == size - 1){
                    board[i][j] = 0;
                    ex = i;
                    ey = j;
                } else {
                    board[i][j] = n++;
                }
            }
        }
    }

    void shuffle(){

        Random r = new Random();

        for(int i = 0; i < 300; i++){
            move(r.nextInt(size), r.nextInt(size));
        }
    }

    public void move(int x, int y){

        if(Math.abs(ex - x) + Math.abs(ey - y) == 1){

            board[ex][ey] = board[x][y];
            board[x][y] = 0;

            ex = x;
            ey = y;
        }
    }

    public boolean win(){

        int n = 1;

        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){

                if(i == size - 1 && j == size - 1)
                    return board[i][j] == 0;

                if(board[i][j] != n++)
                    return false;
            }
        }
        return true;
    }
}