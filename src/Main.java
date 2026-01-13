public class Main {

    public static void main(String[] args) {

        TrafficLights simulator =
                new TrafficLights(TrafficLight.RED);

        for (int i = 0; i < 6; i++) {
            System.out.println(simulator);
            simulator.changeColor();
        }
    }
}
