import java.util.stream.Stream;

public class nested_inference {
  static <T> T first(T left, T right) {
    return left;
  }

  static <T> T identity(T value) {
    return value;
  }

  public static void main(String[] args) {
    Stream<String> left = Stream.of("first");
    System.out.println(Stream.concat(left, Stream.of("second")).count());
    System.out.println(first("left", identity("right")).length());
  }
}
