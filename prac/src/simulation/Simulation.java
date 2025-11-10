package simulation;

import java.util.Scanner;

public class Simulation {

    public static void main(String[] args) {

        World world=new World();
        System.out.println("Input Grid");
        world.buildGrid();
        boolean flag=true;
        int step=1;
        Scanner sc=new Scanner(System.in);

        while(flag){
            world.printWorld();
            System.out.println("Press Enter to continue (or) Press any other key to exit ");
            String s=sc.nextLine();

            if(!s.isEmpty()){
                System.out.println("Thanks for running 2D predator-prey simulation");
                flag=false;
                break;

            }
            System.out.println("STEP: " +step);

            //Predator moves first
            world.moveCraters();
            step++;
        }

    }
}
