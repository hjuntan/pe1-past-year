class Test5 {
  public static void main(String[] args) {
    CS2030STest we = new CS2030STest();

    Road road = new Road(3, 4);
    we.expect("Create a road with 3 lanes, a max queue capacity of 4.",
        () -> road.toString().trim(),
        "[ 0:[ ], 1:[ ], 2:[ ] ]");

    Road crossing = new Road(1, 1);
    we.expect("Create a road with 1 lane, a max queue capacity of 1.",
        () -> crossing.toString().trim(),
        "[ 0:[ ] ]");

    Junction j = new Junction(road, crossing);

    Car c0 = new Car();
    Car c1 = new Car();

    we.expect("Create a new Car.",
        () -> c0.toString().trim(),
        "C0");
    
    we.expect("Create another Car.",
        () -> c1.toString().trim(),
        "C1");

    Pedestrian p0 = new Pedestrian();
    Pedestrian p1 = new Pedestrian();

    we.expect("Create a new Pedestrian.",
        () -> p0.toString().trim(),
        "P0");
    
    we.expect("Create another Pedestrian.",
        () -> p1.toString().trim(),
        "P1");

    we.expect("Create a Junction and check if the Pedestrian can cross using" +
        " Pedestrian::canCross.",
        () -> p0.canCross(j),
        false);

    we.expect("Check if the Car can cross using Car::canCross.",
        () -> c0.canCross(j),
        true);

    c0.waitAt(j);
    c1.waitAt(j);
    p0.waitAt(j);
    p1.waitAt(j);

    we.expect("Both cars wait at the junction using Car::waitAt.",
        () -> road.toString().trim(),
        "[ 0:[ C0 ], 1:[ C1 ], 2:[ ] ]");

    we.expect("One pedestrian waits at the junction using Pedestrian::waitAt. " +
        "The other pedestrian leaves as the queue capacity is only 1.",
        () -> crossing.toString().trim(),
        "[ 0:[ P0 ] ]");
  }
}
