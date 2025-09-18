enum TrafficLight{
    // set options for our enum
    Green(10), Yellow(2), Red(12);

    // variable to store the duration of each light
    private final int duration;

    /**
     * Construct a TrafficLight
     * @param duration the duration of the light
     */
    TrafficLight(int duration){
        this.duration = duration;
    }

    /**
     * @return duration of the light
     */
    public int getDuration(){
        return this.duration;
    }

    /**
     * Returns the next light
     * @return TrafficLight for the next light
     */
    public TrafficLight next(){
        return switch (this){
            case Green -> Yellow;
            case Yellow -> Red;
            case Red -> Green;
        };
    }
}



public class Main {
    public static void main(String[] args) {
        System.out.println("Enums!");


        // Using an enhanced for loop to print out all the options a traffic light can have
        System.out.println("States of the Light");
        for(TrafficLight tl : TrafficLight.values()){
            System.out.println(tl);
        }


        System.out.println("Start Simulation of Traffic Light Progression");
        // create a green traffic light
        TrafficLight tl = TrafficLight.Green;

        for (int i =0; i<10; i++) {
            // print out the current light
            System.out.printf("The light is %s for %d seconds.%n", tl, tl.getDuration());

            // move to the next light in the sequence
            tl = tl.next();
        }



    }
}