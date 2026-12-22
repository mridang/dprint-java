package dev.mridang.dprint.catalog.v22fresh;

/** Holds members that change in breaking ways. */
public class FMembers {
  /** Is boxed soon. */
  public int boxF;

  /** Creates it. */
  public FMembers() {}

  /** Is public now. */
  void toPkg() {}

  /**
   * Returns an int.
   *
   * @return the value
   */
  public Integer retInt() {
    return 0;
  }

  /**
   * Takes an int.
   *
   * @param a the value
   */
  public void parInt(Integer a) {}

  /** Is protected now. */
  protected static class ProtN {
    /** Creates it. */
    public ProtN() {}
  }
}
