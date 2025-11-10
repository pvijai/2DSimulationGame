    package simulation;

    import java.util.Arrays;
    import java.util.Collections;

    public abstract class Organism {
        protected int row,col;
        protected World world;
        protected int surviveCounter;
        protected boolean organismMoved;
        public Organism(int row,int col,World world){
            this.row=row;
            this.col=col;
            this.world=world;
            this.surviveCounter=0;
            this.organismMoved=false;
        }
        public char getChar() {
            return ' '; }
        public abstract void move();

        public boolean moveToAdjacentCell(int newRow,int newCol){
            if(newRow>=0 &&newRow<20 && newCol>=0 &&newCol<20 && world.getInstanceFromGrid(newRow,newCol) == null){

                world.setInstanceToGrid(row,col,null);
                world.setInstanceToGrid(newRow,newCol,this);
                row=newRow;
                col=newCol;
                return true;
            }
            return false;
        }
            public abstract int breed();
            public int[][] getRandomDirection(){
                int directions[][]={{0,1},{0,-1},{1,0},{-1,0}};
                Collections.shuffle(Arrays.asList(directions));
                return directions;
            }
        public abstract Organism createOrganism(int row,int col);
            public void breedChecker(int row,int col){

                if(surviveCounter>=breed()) {
                    for (int i[] : getRandomDirection()) {
                        int newRow = i[0] + row;
                        int newCol = i[1] + col;

                        if (newRow >= 0 && newRow < 20 && newCol >= 0 && newCol < 20 && world.getInstanceFromGrid(newRow, newCol) == null) {
                            Organism offspring=createOrganism(newRow,newCol);
                            world.setInstanceToGrid(newRow, newCol, offspring);
                            offspring.organismMoved=true; //marking newly created offspring as moved, as it may create new offspring immediately before 3 steps
                            surviveCounter=0;

                            return;
                        }
                    }

                }
        }
    }
