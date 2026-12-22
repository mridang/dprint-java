package dev.mridang.dprint.catalog.v21safe;

import java.util.List;

/** Holds methods that change in safe ways. */
public class NbMethods {
  /** Is a list. */
  public static final List<String> LIST = List.of("a", "b");

  /** Is the first field. */
  public int f1;

  /** Is the second field. */
  public int f2;

  static {
    System.getProperty("x");
  }

  /** Creates it. */
  public NbMethods() {}

  /** Throws an unchecked exception. */
  public void unthrow() {}

  /**
   * Has varargs.
   *
   * @param <T> the type
   * @param a the values
   */
  @SafeVarargs
  public final <T> void sv(T... a) {}

  /** Is not synchronized. */
  public synchronized void sync() {}

  /**
   * Has a parameter.
   *
   * @param a the value
   */
  public void fp(final int a) {}

  /** Is not deprecated. */
  public void dep() {}

  /**
   * Is documented.
   *
   * @since 2.0
   */
  public void documented() {}

  void hidden2() {}

  /**
   * Has a type parameter.
   *
   * @param <T> the type
   * @param a the value
   */
  public <T> void gm(T a) {}

  /**
   * Has a type parameter.
   *
   * @param <T> the type
   * @param a the value
   * @param b the count
   */
  public <T> void gm(T a, int b) {}

  private int secret;

  private int added;
}
