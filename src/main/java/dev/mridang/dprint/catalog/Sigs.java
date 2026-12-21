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
   * @param b the b
   * @return a
   */
  public int addParam(int a, int b) {
    return a;
  }

  /**
   * Swaps parameter order.
   *
   * @param b the b
   * @param a the a
   */
  public void swap(int b, String a) {}

  /**
   * Changes a generic argument.
   *
   * @param a the a
   */
  public void gen(List<Integer> a) {}

  /**
   * Varargs becomes an array.
   *
   * @param a the a
   */
  public void va(String[] a) {}

  /**
   * Array becomes varargs.
   *
   * @param a the a
   */
  public void av(String... a) {}

  /**
   * Return type narrows to a subtype.
   *
   * @return a number
   */
  public Integer retSub() {
    return 1;
  }

  /**
   * Return type widens to a supertype.
   *
   * @return an integer
   */
  public Number retSuper() {
    return 1;
  }

  /**
   * Return type void becomes int.
   *
   * @return one
   */
  public int v2i() {
    return 1;
  }

  /**
   * Return type int becomes void.
   *
   */
  public void i2v() {}

  /**
   * Return generic argument changes.
   *
   * @return the list
   */
  public List<Integer> lst() {
    return null;
  }

  /**
   * Parameter widens from int to long.
   *
   * @param a the a
   */
  public void widenP(long a) {}

  /**
   * Parameter becomes Object.
   *
   * @param a the a
   */
  public void toObj(Object a) {}

  /**
   * Parameter is renamed only.
   *
   * @param renamed the renamed
   */
  public void rn(int renamed) {}

  /**
   * Return type widens from int to long.
   *
   * @return one
   */
  public long widenRet() {
    return 1;
  }

  /** Nested type with a constructor whose parameter type changes. */
  public static class Ctor {
    /**
     * Creates it.
     *
     * @param a the a
     */
    public Ctor(Integer a) {}
  }
}
