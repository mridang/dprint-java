package dev.mridang.dprint.catalog.v21safe;

import java.util.List;

/** Holds methods that change in safe ways. */
public class NbMethods {
  /** Is a list. */
  public static final List<String> LIST = List.of("a");

  /** Is the second field. */
  public int f2;

  /** Is the first field. */
  public int f1;

  /** Creates it. */
  public NbMethods() {}

  /** Throws an unchecked exception. */
  public void unthrow() throws IllegalStateException {}

  /**
   * Has varargs.
   *
   * @param <T> the type
   * @param a the values
   */
  public final <T> void sv(T... a) {}

  /** Is not synchronized. */
  public void sync() {}

  /**
   * Has a parameter.
   *
   * @param a the value
   */
  public void fp(int a) {}

  /**
   * Is deprecated.
   *
   * @deprecated use something else
   */
  @Deprecated
  public void dep() {}

  /** Is documented. */
  public void documented() {}

  void hidden() {}

  /**
   * Has a type parameter.
   *
   * @param <T> the type
   * @param a the value
   */
  public <T> void gm(T a) {}

  private long secret;
}
