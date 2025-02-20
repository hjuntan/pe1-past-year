class Test3 {
  public static void main(String[] args) {
    CS2030STest we = new CS2030STest();

    Road r = new Road(3, 4);
    we.expect("Road::toString returns the correct string",
        () -> r.toString().trim(),
        "[ 0:[ ], 1:[ ], 2:[ ] ]");

    r.pickBestLane().enq(new Crossable(4));
    we.expect("Enqueue a new Crossable with time-to-cross of 4.",
        () -> r.toString().trim(),
        "[ 0:[ Crossable: 4.0 ], 1:[ ], 2:[ ] ]");
    
    r.pickBestLane().enq(new Crossable(2));
    we.expect("Enqueue a new Crossable with time-to-cross of 2.",
        () -> r.toString().trim(),
        "[ 0:[ Crossable: 4.0 ], 1:[ Crossable: 2.0 ], 2:[ ] ]");

    r.pickBestLane().enq(new Crossable(6));
    we.expect("Enqueue a new Crossable with time-to-cross of 6.",
        () -> r.toString().trim(),
        "[ 0:[ Crossable: 4.0 ], 1:[ Crossable: 2.0 ], 2:[ Crossable: 6.0 ] ]");

    r.pickBestLane().enq(new Crossable(3));
    we.expect("Enqueue a new Crossable with time-to-cross of 3.",
        () -> r.toString().trim(),
        "[ 0:[ Crossable: 4.0 Crossable: 3.0 ], 1:[ Crossable: 2.0 ], 2:[ Crossable: 6.0 ] ]");

    r.turnGreen(4.5);
    we.expect("Turn light green for a duration of 4.5 units.",
        () -> r.toString().trim(),
        "[ 0:[ Crossable: 3.0 ], 1:[ ], 2:[ Crossable: 6.0 ] ]");

  }
}
