import java.util.DoubleSummaryStatistics;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.LongStream;

public class stream_numbers {
  static void show(double x) {
    System.out.println(Double.doubleToLongBits(x));
  }

  static void stats(double[] values) {
    DoubleSummaryStatistics s = DoubleStream.of(values).summaryStatistics();
    show(s.getSum());
    show(s.getAverage());
    show(s.getMin());
    show(s.getMax());
    show(DoubleStream.of(values).sum());
    show(DoubleStream.of(values).average().getAsDouble());
    show(DoubleStream.of(values).min().getAsDouble());
    show(DoubleStream.of(values).max().getAsDouble());
    show(DoubleStream.of(values).boxed().collect(Collectors.<Double>summingDouble(x -> x.doubleValue())));
    show(DoubleStream.of(values).boxed().collect(Collectors.<Double>averagingDouble(x -> x.doubleValue())));
  }

  public static void main(String[] args) {
    stats(new double[] {1.0e16, 1.0, 1.0, -1.0e16});
    stats(new double[] {0.0, -0.0});
    stats(new double[] {-0.0, 0.0});
    stats(new double[] {1.0, Double.NaN, -1.0});
    stats(new double[] {Double.POSITIVE_INFINITY, 1.0});
    stats(new double[] {Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY});
    DoubleSummaryStatistics a = new DoubleSummaryStatistics();
    DoubleSummaryStatistics b = new DoubleSummaryStatistics();
    a.accept(-1.0e16);
    b.accept(1.0e16);
    b.accept(1.0);
    a.combine(b);
    show(a.getSum());
    show(a.getAverage());
    System.out.println(DoubleStream.empty().average().isPresent());
    System.out.println(LongStream.empty().average().isPresent());
    show(LongStream.of(Long.MAX_VALUE, Long.MAX_VALUE).average().getAsDouble());
    show(LongStream.of(Long.MAX_VALUE, Long.MIN_VALUE).average().getAsDouble());
    try {
      System.out.println(LongStream.range(Long.MIN_VALUE, 0L).limit(3).sum());
      System.out.println(LongStream.rangeClosed(Long.MIN_VALUE, Long.MAX_VALUE).limit(3).sum());
    } catch (IllegalArgumentException e) {
      System.out.println("rejected range");
    }
    System.out.println(LongStream.rangeClosed(Long.MAX_VALUE - 2, Long.MAX_VALUE).sum());
  }
}
