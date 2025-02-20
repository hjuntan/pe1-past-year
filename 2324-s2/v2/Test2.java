class Test2 {
  public static void main(String[] args) {

    Seq<Queue<Integer>> seq = new Seq<>(3);
    Queue<Integer> q0 = new Queue<>(2);
    Queue<Integer> q1 = new Queue<>(2);
    Queue<Integer> q2 = new Queue<>(2);
    seq.set(0, q0);
    seq.set(1, q1);
    seq.set(2, q2);

    CS2030STest we = new CS2030STest();
    we.expect("Seq::toString returns the correct string",
        () -> seq.toString().trim(),
        "[ 0:[ ], 1:[ ], 2:[ ] ]");

    q0.enq(10);
    we.expect("Correctly enqueuing 10 to queue 0.",
        () -> seq.toString().trim(),
        "[ 0:[ 10 ], 1:[ ], 2:[ ] ]");
    q2.enq(20);
    we.expect("Correctly enqueuing 20 to queue 2.",
        () -> seq.toString().trim(),
        "[ 0:[ 10 ], 1:[ ], 2:[ 20 ] ]");

    we.expect("Seq::min returns the correct queue (with index 1).",
        () -> seq.min(),
        q1);
    
    q1.enq(30);
    q1.enq(40);
    we.expect("Correctly enqueuing 30 and 40 to queue 1. " +
        "Seq::min returns the correct queue (with index 0).",
        () -> seq.toString().trim(),
        "[ 0:[ 10 ], 1:[ 30 40 ], 2:[ 20 ] ]");

    we.expect("Seq::min returns the correct queue (with index 0). " +
        "Break ties by returning smallest index.",
        () -> seq.min(),
        q0);
  }
}
