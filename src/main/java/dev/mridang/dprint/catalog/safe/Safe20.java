package dev.mridang.dprint.catalog.safe;

/** Fixtures for changes that do not break callers. */
public class Safe20 {
  /** Creates it. */
  public Safe20() {}

  /**
   * Returns a value.
   *
   * @param a the input
   * @return the output
   */
  public int body(int a) {
    return a + 2;
  }

  /** Is documented in a clearer way. */
  public void doc() {}

  /** Becomes public. */
  public void protVis() {}

  /** Loses final. */
  public void fin() {}

  /**
   * Has a parameter that is renamed.
   *
   * @param renamed the value
   */
  public void renamedParam(int renamed) {}

  private void privRenamed() {}

  /**
   * Is old.
   *
   * @deprecated use body
   */
  @Deprecated
  public void dep() {}

  /**
   * Returns a number.
   *
   * @return the number
   */
  public Integer narrow() {
    return 1;
  }

  /**
   * Returns an int.
   *
   * @return the int
   */
  public int v2i() {
    return 0;
  }

  /**
   * Takes an int.
   *
   * @param a the value
   */
  public void widenP(long a) {}

  /**
   * Takes a string.
   *
   * @param a the value
   */
  public void toObj(Object a) {}

  /**
   * Takes an array.
   *
   * @param a the values
   */
  public void arr(String... a) {}

  /**
   * Has a bound.
   *
   * @param <T> the type
   * @param a the value
   */
  public <T> void bound(T a) {}

  /**
   * Has a type parameter.
   *
   * @param <E> the type
   * @param a the value
   */
  public <E> void renameTp(E a) {}

  /** Comes second. */
  public void order2() {}

  /** Comes first. */
  public void order1() {}

  /** Has no throws yet. */
  public void unchecked() {}
}
