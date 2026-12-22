package dev.mridang.dprint.catalog;

import java.util.List;

/** Is the class for signature changes. */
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
   * Swaps its parameters.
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
   * Stops being varargs.
   *
   * @param a the a
   */
  public void va(String[] a) {}

  /**
   * Becomes varargs.
   *
   * @param a the a
   */
  public void av(String... a) {}

  /**
   * Return type narrows.
   *
   * @return a number
   */
  public Integer retSub() {
    return 1;
  }

  /**
   * Return type widens.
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
   * Return generic changes.
   *
   * @return the list
   */
  public List<Integer> lst() {
    return null;
  }

  /**
   * Parameter widens.
   *
   * @param a the a
   */
  public void widenP(long a) {}

  /**
   * Parameter widens to object.
   *
   * @param a the a
   */
  public void toObj(Object a) {}

  /**
   * Parameter is renamed.
   *
   * @param renamed the renamed
   */
  public void rn(int renamed) {}

  /**
   * Return widens.
   *
   * @return the value
   */
  public long widenRet() {
    return 1;
  }

  /** Has a constructor that changes. */
  public static class Ctor {
    /**
     * Creates it.
     *
     * @param a the a
     */
    public Ctor(Integer a) {}
  }
}
