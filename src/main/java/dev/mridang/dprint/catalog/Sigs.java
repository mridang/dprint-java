package dev.mridang.dprint.catalog;

import java.util.List;

/** Fixtures for signature changes. */
public class Sigs {
  /** Creates it. */
  public Sigs() {}

  /**
   * Gains a parameter.
   *
   * @param a the a
   * @return a
   */
  public int addParam(int a) {
    return a;
  }

  /**
   * Swaps parameter order.
   *
   * @param a the a
   * @param b the b
   */
  public void swap(String a, int b) {}

  /**
   * Changes a generic argument.
   *
   * @param a the a
   */
  public void gen(List<String> a) {}

  /**
   * Varargs becomes an array.
   *
   * @param a the a
   */
  public void va(String... a) {}

  /**
   * Array becomes varargs.
   *
   * @param a the a
   */
  public void av(String[] a) {}

  /**
   * Return type narrows to a subtype.
   *
   * @return a number
   */
  public Number retSub() {
    return 1;
  }

  /**
   * Return type widens to a supertype.
   *
   * @return an integer
   */
  public Integer retSuper() {
    return 1;
  }

  /** Return type void becomes int. */
  public void v2i() {}

  /**
   * Return type int becomes void.
   *
   * @return one
   */
  public int i2v() {
    return 1;
  }

  /**
   * Return generic argument changes.
   *
   * @return the list
   */
  public List<String> lst() {
    return null;
  }

  /**
   * Parameter widens from int to long.
   *
   * @param a the a
   */
  public void widenP(int a) {}

  /**
   * Parameter becomes Object.
   *
   * @param a the a
   */
  public void toObj(String a) {}

  /**
   * Parameter is renamed only.
   *
   * @param old the old
   */
  public void rn(int old) {}

  /**
   * Return type widens from int to long.
   *
   * @return one
   */
  public int widenRet() {
    return 1;
  }

  /** Nested type with a constructor whose parameter type changes. */
  public static class Ctor {
    /**
     * Creates it.
     *
     * @param a the a
     */
    public Ctor(String a) {}
  }
}
