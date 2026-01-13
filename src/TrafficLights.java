public class TrafficLights {

    private TrafficLight currentLight;

    public TrafficLights(TrafficLight currentLight) {
        this.currentLight = currentLight;
    }

    public void changeColor() {
        switch (currentLight) {
            case RED:
                currentLight = TrafficLight.GREEN;
                break;
            case GREEN:
                currentLight = TrafficLight.YELLOW;
                break;
            case YELLOW:
                currentLight = TrafficLight.RED;
                break;
        }
    }

    @Override
    public String toString() {
        return "Current traffic light: " + currentLight;
    }
}
