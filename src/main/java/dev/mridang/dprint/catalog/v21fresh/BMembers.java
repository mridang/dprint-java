package dev.mridang.dprint.catalog.v21fresh;

import java.util.Collection;

/** Holds members that change in breaking ways. */
public class BMembers {
  /** Creates it. */
  public BMembers() {}

  /** Is a static field that becomes final. */
  public static final int sf = 0;

  /** Is a static field that changes type. */
  public static String sfs;

  /** Is a long constant. */
  public static final long BIG = 1L;

  /**
   * Gains a throws clause.
   *
   * @throws java.io.IOException on failure
   */
  public static void thr() throws java.io.IOException {}

  /**
   * Returns a generic.
   *
   * @param <T> the type
   * @param a the value
   * @return the value
   */
  public <T> java.util.List<T> get(T a) {
    return null;
  }

  /**
   * Has a bound that narrows.
   *
   * @param <T> the type
   * @param a the value
   */
  public <T extends Number> void nb(T a) {}

  /**
   * Loses a parameter.
   *
   * @param a the first
   * @param b the second
   */
  public void rm(int a, int b) {}

  /**
   * Returns an array.
   *
   * @return the array
   */
  public int[] arr() {
    return null;
  }

  /**
   * Takes a collection.
   *
   * @param a the values
   */
  public void coll(Collection<String> a) {}
}
