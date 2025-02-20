class Test4 {
  public static void main(String[] args) {

    Road road = new Road(3, 4);
    road.pickBestLane().enq(new Crossable(4));
    road.pickBestLane().enq(new Crossable(2));
    road.pickBestLane().enq(new Crossable(6));
    road.pickBestLane().enq(new Crossable(3));

    CS2030STest we = new CS2030STest();
    we.expect("Create a road with 3 lanes, a max queue capacity of 4, and" +
        " then enqueue four Crossables.",
        () -> road.toString().trim(),
        "[ 0:[ Crossable: 4.0 Crossable: 3.0 ], 1:[ Crossable: 2.0 ], 2:[ Crossable: 6.0 ] ]");

    Road crossing = new Road(1, 1);
    crossing.pickBestLane().enq(new Crossable(10));
    we.expect("Create a road with 1 lane, a max queue capacity of 1, and" +
        " then enqueue one Crossable.",
        () -> crossing.toString().trim(),
        "[ 0:[ Crossable: 10.0 ] ]");

    Junction j = new Junction(road, crossing);

    we.expect("Checks if Function::getSignal returns Junction.CAR_CAN_CROSS",
        () -> j.getSignal() == Junction.CAR_CAN_CROSS,
        true);

    we.expect("Checks if Function::getSignal does not return Junction.PEDESTRIAN_CAN_CROSS",
        () -> j.getSignal() == Junction.PEDESTRIAN_CAN_CROSS,
        false);

    j.allowPedestrianToCross(15);

    we.expect("Allow pedestrians to cross for a duration of 15 units. Crossing should be empty.",
        () -> crossing.toString().trim(),
        "[ 0:[ ] ]");

    we.expect("Checks if Function::getSignal does not return Junction.CAR_CAN_CROSS",
        () -> j.getSignal() == Junction.CAR_CAN_CROSS,
        false);

    we.expect("Checks if Function::getSignal returns Junction.PEDESTRIAN_CAN_CROSS",
        () -> j.getSignal() == Junction.PEDESTRIAN_CAN_CROSS,
        true);

    j.allowCarToCross(4.5);

    we.expect("Allow cars to cross for a duration of 4.5 units. Some cars remain.",
        () -> road.toString().trim(),
        "[ 0:[ Crossable: 3.0 ], 1:[ ], 2:[ Crossable: 6.0 ] ]");

    we.expect("Checks if Function::getSignal returns Junction.CAR_CAN_CROSS",
        () -> j.getSignal() == Junction.CAR_CAN_CROSS,
        true);

    we.expect("Checks if Function::getSignal does not return Junction.PEDESTRIAN_CAN_CROSS",
        () -> j.getSignal() == Junction.PEDESTRIAN_CAN_CROSS,
        false);
  }
}
