package dev.mridang.dprint.catalog.fresh;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/** Fixtures for breaking changes that are tried for the first time. */
public class Fresh20 {
  /** Creates it. */
  public Fresh20() {}

  /** Is an int. */
  public long pubField;

  /** Is public. */
  protected int toProt;

  /**
   * Takes varargs.
   *
   * @param a the values
   */
  public void vl(long... a) {}

  /**
   * Takes a nested generic.
   *
   * @param m the map
   */
  public void nest(Map<String, List<String>> m) {}

  /**
   * Takes an array.
   *
   * @param a the array
   */
  public void dim(int[][] a) {}

  private void toPriv() {}

  /**
   * Returns a list.
   *
   * @return the list
   */
  public java.util.Set<String> coll() {
    return null;
  }

  /**
   * Throws one exception.
   *
   * @throws IOException on failure
   * @throws java.util.concurrent.TimeoutException on timeout
   */
  public void multiThrows() throws IOException, java.util.concurrent.TimeoutException {}

  /**
   * Has a bound.
   *
   * @param <T> the type
   * @param a the value
   */
  public <T extends Number & Comparable<T>> void inter(T a) {}

  /**
   * Takes an object.
   *
   * @param o the value
   */
  public void narrowP(String o) {}

  static class ProtNested {}
}
