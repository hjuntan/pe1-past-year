public class Seq<T extends Comparable<T>> {
  private T[] array;

  public Seq(int size) {
    @SuppressWarnings("unchecked")
    T[] temp = (T[]) new Comparable<?>[size];
    this.array = temp;
  }

  public void set(int index, T item) {
    if (index < this.array.length) {
      this.array[index] = item;
    }
  }

  public T get(int index) {
    return this.array[index];
  }

  public int size() {
    return this.array.length;
  }

  public T min() {
    T minimum = this.array[0];

    for (int i = 0; i < this.array.length; i++) {
      if (this.array[i].compareTo(minimum) < 0) {
        minimum = this.array[i];
      }
    }
    return minimum;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder("[ ");
    for (int i = 0; i < this.array.length; i++) {
      s.append(i + ":" + this.array[i]);
      if (i != this.array.length - 1) {
        s.append(", ");
      }
    }
    return s.append(" ]").toString();
  }
}
