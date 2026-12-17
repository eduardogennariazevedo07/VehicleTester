package exercises.VehicleTester;


@FunctionalInterface
interface InnerVehicle {

    public void startStop();
    
}

public class Vehicle implements InnerVehicle{
    
    private boolean on = false;
    private double speed = 0;
    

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


    public double getSpeed() {
        return speed;
    }


    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void speedUp(){
        if(on == false){
            System.out.println("The car must be on first!");
            
        }else{
        setSpeed(speed + 10);
        System.out.println("Actual speed: "+getSpeed());
        }
    }


    
}
