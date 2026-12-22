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
   * @return a
   */
  public int addParam(int a) {
    return a;
  }

  /**
   * Swaps its parameters.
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
   * Stops being varargs.
   *
   * @param a the a
   */
  public void va(String... a) {}

  /**
   * Becomes varargs.
   *
   * @param a the a
   */
  public void av(String[] a) {}

  /**
   * Return type narrows.
   *
   * @return a number
   */
  public Number retSub() {
    return 1;
  }

  /**
   * Return type widens.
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
   * Return generic changes.
   *
   * @return the list
   */
  public List<String> lst() {
    return null;
  }

  /**
   * Parameter widens.
   *
   * @param a the a
   */
  public void widenP(int a) {}

  /**
   * Parameter widens to object.
   *
   * @param a the a
   */
  public void toObj(String a) {}

  /**
   * Parameter is renamed.
   *
   * @param old the old
   */
  public void rn(int old) {}

  /**
   * Return widens.
   *
   * @return the value
   */
  public int widenRet() {
    return 1;
  }

  /** Has a constructor that changes. */
  public static class Ctor {
    /**
     * Creates it.
     *
     * @param a the a
     */
    public Ctor(String a) {}
  }
}
