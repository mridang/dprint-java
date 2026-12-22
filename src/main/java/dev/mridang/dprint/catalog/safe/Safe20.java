package dev.mridang.dprint.catalog.safe;

/** Is the main class for the safe changes. */
public class Safe20 {
  /** Creates it. */
  public Safe20() {}

  /** Comes first. */
  public void order1() {}

  /** Comes second. */
  public void order2() {}

  /**
   * Changes its body.
   *
   * @param a the value
   * @return the result
   */
  public int body(int a) {
    return a + 1;
  }

  /** Is documented. */
  public void doc() {}

  /** Is protected. */
  protected void protVis() {}

  /** Is final. */
  public final void fin() {}

  /**
   * Has a parameter that is renamed.
   *
   * @param old the value
   */
  public void renamedParam(int old) {}

  private void priv() {}

  /** Is not deprecated yet. */
  public void dep() {}

  /**
   * Returns a number.
   *
   * @return the number
   */
  public Number narrow() {
    return 1;
  }

  /** Returns nothing. */
  public void v2i() {}

  /**
   * Takes an int.
   *
   * @param a the value
   */
  public void widenP(int a) {}

  /**
   * Takes a string.
   *
   * @param a the value
   */
  public void toObj(String a) {}

  /**
   * Takes an array.
   *
   * @param a the value
   */
  public void arr(String[] a) {}

  /**
   * Has a bound.
   *
   * @param <T> the type
   * @param a the value
   */
  public <T extends Number> void bound(T a) {}

  /**
   * Has a type parameter that is renamed.
   *
   * @param <T> the type
   * @param a the value
   */
  public <T> void renameTp(T a) {}

  /** Has no throws yet. */
  public void unchecked() {}
}
