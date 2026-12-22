package dev.mridang.dprint.catalog.fresh;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/** Fixtures for breaking changes that are tried for the first time. */
public class Fresh20 {
  /** Creates it. */
  public Fresh20() {}

  /** Is an int. */
  public int pubField;

  /** Is public. */
  public int toProt;

  /**
   * Takes varargs.
   *
   * @param a the values
   */
  public void vl(int... a) {}

  /**
   * Takes a nested generic.
   *
   * @param m the map
   */
  public void nest(Map<String, List<Integer>> m) {}

  /**
   * Takes an array.
   *
   * @param a the array
   */
  public void dim(int[] a) {}

  /** Is public now. */
  public void toPriv() {}

  /**
   * Returns a list.
   *
   * @return the list
   */
  public List<String> coll() {
    return null;
  }

  /**
   * Throws one exception.
   *
   * @throws IOException on failure
   */
  public void multiThrows() throws IOException {}

  /**
   * Has a bound.
   *
   * @param <T> the type
   * @param a the value
   */
  public <T extends Comparable<T>> void inter(T a) {}

  /**
   * Takes an object.
   *
   * @param o the value
   */
  public void narrowP(Object o) {}

  /** Is a protected nested class. */
  protected static class ProtNested {
    /** Creates it. */
    public ProtNested() {}
  }
}
