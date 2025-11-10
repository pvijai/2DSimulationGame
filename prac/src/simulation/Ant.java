package simulation;

import java.util.Arrays;
import java.util.Collections;

public class Ant extends Organism {
    public Ant(int row,int col,World world){
        super(row,col,world);
    }

    public void move(){

        for(int i[]:getRandomDirection()){
            int newRow=i[0]+row;
            int newCol=i[1]+col;

            if(moveToAdjacentCell(newRow,newCol))
                break;
        }
        breedChecker(row,col);
        surviveCounter++;
        organismMoved=true;

    }
    public Organism createOrganism(int row, int col) {
        return new Ant(row,col,world);
    }
    public int breed(){
        return 3;
    }
    public char getChar(){
        return 'O';
    }
}
