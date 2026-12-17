package exercises.VehicleTester;
import java.util.Scanner;

public class Actions extends Vehicle{

    
    
    private int input = 9;

    public int getInput() {
        return input;
    }

    public void setInput(int input) {
        this.input = input;
    }

    public void showOptions(){  
        Scanner sc = new Scanner(System.in);



        while (getInput() != 0){
        
        System.out.println("1 - Status");
        System.out.println("2 - Turn on/off the vehicle");
        System.out.println("3 - Speed up");
        System.out.println("4 - Speed down");
        System.out.println("5 - Shift up");
        System.out.println("6 - Shift down");
        System.out.println("0 - Quit tester");

        setInput(sc.nextInt());

        switch(input){

            case 1:
                System.out.println("Show status here");
                break;

            case 2:
                startStop();
                break;

            case 3:
                speedUp();
                break;

            case 4:
                speedDown();
                break;
            case 0:
                System.out.println("Endend program");
                break;

        }

     }

    }

    
}
