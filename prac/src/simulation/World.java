package simulation;

import java.util.Random;
import java.util.Arrays;
public class World {

    public Organism grid[][]=new Organism [20][20];

    public void buildGrid(){
        int doodlebugs=5;
        int ants=100;
        Random rand=new Random();

        while(doodlebugs>0){
            int row= rand.nextInt(20);
            int col= rand.nextInt(20);
            if(grid[row][col]==null) {
                grid[row][col] = new Doodlebugs(row,col,this);
                doodlebugs--;
            }
        }
        while(ants>0){
            int row=rand.nextInt(20);
            int col= rand.nextInt(20);
            if(grid[row][col]==null){
                grid[row][col]=new Ant(row,col,this);
                ants--;
            }

        }

    }
    public void moveCraters(){

      for (Organism row[]:grid) {
            for (Organism org:row) {
                if (org != null) {
                    org.organismMoved = false;
                }
            }
        }
        for(int i=0;i<20;i++){
            for(int j=0;j<20;j++){
                if(grid[i][j]  instanceof Doodlebugs  && !grid[i][j].organismMoved)
                    grid[i][j].move();
            }
        }
        for(int i=0;i<20;i++){
            for(int j=0;j<20;j++){
                if(grid[i][j]  instanceof Ant   &&  !grid[i][j].organismMoved)
                    grid[i][j].move();
            }
        }
    }
    public Organism getInstanceFromGrid(int row,int col){
        return grid[row][col];
    }

    public void setInstanceToGrid(int row,int col,Organism organism){

        grid[row][col]=organism;
    }
    public void printWorld(){
        int doodlebugCount=0;
        int antCount=0;
        for(int i=0;i<20;i++){
            for(int j=0;j<20;j++){
                if (grid[i][j] == null)
                    System.out.print("-");
                else{
                System.out.print(grid[i][j].getChar() +"");}
                if(grid[i][j] instanceof Doodlebugs)
                    doodlebugCount++;
                else if(grid[i][j] instanceof Ant)
                    antCount++;
            }
            System.out.println();

        }
        System.out.println("Number of doodlebugs: "+doodlebugCount);
        System.out.println("Number of ants: "+antCount);
        System.out.println("--------------------------------------------------");
    }


}
