import java.util.Scanner;

/**
 * This class implements a pedestrian crossing simulation.
 *
 * @author Ashish Dandekar
 * @version CS2030S AY23/24 Semester 2
 */ 
class JunctionSimulation extends Simulation {

  private Junction junction;

  public static final int CAR = 0;
  public static final int PEDESTRIAN = 1;
  /** 
   * The list of customer arrival events to populate
   * the simulation with.
   */
  public Event[] initEvents;

  /** 
   * Constructor for a bank simulation. 
   *
   * @param sc A scanner to read the parameters from.  
   */
  public JunctionSimulation(Scanner sc) {
    initEvents = new Event[sc.nextInt() + 1];

    int numVehicleLanes = sc.nextInt();
    int vehicleLaneQueueSize = sc.nextInt();
    Road road = new Road(numVehicleLanes, vehicleLaneQueueSize);

    int pedestrianLaneQueueSize = sc.nextInt();
    Road crossing = new Road(1, pedestrianLaneQueueSize);

    this.junction = new Junction(road, crossing);

    int i = 0;
    while (sc.hasNextDouble()) {
      double arrivalTime = sc.nextDouble();
      int type = sc.nextInt();
      if (type == JunctionSimulation.CAR) {
        // TODO: create arrival event here
        // initEvents[i] = 
      } else if (type == JunctionSimulation.PEDESTRIAN) {
        // TODO: create arrival event here
        // initEvents[i] = 
      }
      i += 1;
    }

    // TODO: create signaling event here
    // initEvents[i] = 
  }

  /**
   * Retrieve an array of events to populate the 
   * simulator with.
   *
   * @return An array of events for the simulator.
   */
  @Override
  public Event[] getInitialEvents() {
    return initEvents;
  }
}
