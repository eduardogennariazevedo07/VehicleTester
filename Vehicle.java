package exercises.VehicleTester;


@FunctionalInterface
interface InnerVehicle {

    public void startStop();
    
}

public class Vehicle implements InnerVehicle{
    
    private boolean on = false;
    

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


    
}
