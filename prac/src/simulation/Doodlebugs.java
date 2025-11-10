package simulation;

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class Doodlebugs extends Organism {
    private int doodlebugStarve=0;
    public Doodlebugs(int row,int col,World world){
        super(row,col,world);
    }
    public void move(){
    boolean antPresent=false;
        for(int i[]:getRandomDirection()){
            int newRow=i[0]+row;
            int newCol=i[1]+col;
            if(newRow>=0 &&newRow<20 && newCol>=0 &&newCol<20 && world.getInstanceFromGrid(newRow,newCol) instanceof Ant){

                world.setInstanceToGrid(row,col,null);
                world.setInstanceToGrid(newRow,newCol,this);
                row=newRow;
                col=newCol;
                antPresent=true;
                doodlebugStarve=0;

                break;
            }
        }

        //if ant is not present then move

        if(!antPresent){
            for(int i[]:getRandomDirection()){
                int newRow=i[0]+row;
                int newCol=i[1]+col;

                moveToAdjacentCell(newRow,newCol);
            }
            doodlebugStarve++;
            //remove doodlebug from the grid if it has'nt eaten at the end of three steps
            if(doodlebugStarve >=3)
                world.setInstanceToGrid(row,col,null);
        }
        surviveCounter++;
        breedChecker(row,col);
        organismMoved=true;
    }
    public int breed(){
        return 8;
    }

    @Override
    public Organism createOrganism(int row, int col) {
        return new Doodlebugs(row,col,world);
    }

    public char getChar(){
        return 'X';
    }

}
