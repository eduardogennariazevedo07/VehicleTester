package exercises.VehicleTester;


@FunctionalInterface
interface InnerVehicle {

    public void startStop();
    
}

public class Vehicle implements InnerVehicle{
    
    private boolean on = false;
    private int speed = 0;
    

    @Override
    public void startStop() {

        if (on == false){
            System.out.println("Turning the vehicle on...");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            on = true;
            System.out.println("--> The vehicle is on \n");
            
        }
        else if(on == true && getSpeed() > 0){
            System.out.println("The car must stop before turning it off");
        }
        else{
            System.out.println("Turning the vehicle off...");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            on = false;
            System.out.println("--> The vehicle is off \n");
        }
    }


    public int getSpeed() {
        return speed;
    }


    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void speedUp(){
        if(on == false){
            System.out.println("The car must be on first!");
            
        }else{
        setSpeed(speed + 10);
        System.out.println("The car speeded up!");
        System.out.println("Actual speed: "+getSpeed() + " km/h");
        }
    }

    public void speedDown(){
        if(on == false){
            System.out.println("The car must be on first!");
        }
        else if(getSpeed() - 10 <= 0){
            setSpeed(0);
            System.out.println("The car is not moving");
            System.out.println("Actual speed: "+ getSpeed()+ " km/h");
        }
        
        else{
            setSpeed(speed -10);
            System.out.println("The car speeded down!");
            System.out.println("Actual speed: "+getSpeed()+ " km/h");
        }
    }
    
    public void showStatus(){
        System.out.println("--> Car status:");
        String status = (on == false) ? "The car is: OFF" : "The car is: ON";
        System.out.println(status);

        System.out.println("Actual speed: " + getSpeed());
        System.out.println("Actual gear: IMPLEMENT GEAR TRACK HERE");
    }
    
}
