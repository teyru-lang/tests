import java.util.stream.Stream;

public class stream_close {
  static StringBuilder calls = new StringBuilder();

  static Stream<String> named(String name) {
    return Stream.of(name).onClose(() -> { calls.append(name); });
  }

  public static void main(String[] args) {
    Stream<String> left = named("L");
    Stream<String> right = named("R");
    Stream<String> both = Stream.concat(left, right);
    System.out.println(both.count());
    both.close();
    both.close();
    left.close();
    right.close();
    System.out.println(calls.toString());
    try {
      Stream.concat(left, named("X"));
    } catch (IllegalStateException expected) {
      System.out.println("reused");
    }
    try {
      both.onClose(() -> { calls.append("late"); });
    } catch (IllegalStateException expected) {
      System.out.println("closed");
    }
    Stream<String> fail = named("A").onClose(() -> { throw new IllegalStateException("first"); })
        .onClose(() -> { calls.append("B"); });
    try {
      fail.close();
    } catch (IllegalStateException e) {
      System.out.println(e.getMessage());
    }
    try {
      fail.close();
    } catch (IllegalStateException e) {
      System.out.println("ran twice");
    }
    System.out.println(calls.toString());
  }
}
