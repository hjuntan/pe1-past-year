import java.util.Arrays;

class Test1 {
  public static void main(String[] args) {
    CS2030STest we = new CS2030STest();

    we.expect("Crossable::toString returns the correct string",
        () -> new Crossable(2.0).toString().trim(),
        "Crossable: 2.0");

    we.expect("Crossable::getTimeToCross returns the value",
        () -> new Crossable(3.0).getTimeToCross(),
        3.0);

  }
}
