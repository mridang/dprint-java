package dev.mridang.dprint.catalog.v22fresh;

/** Holds members that change in breaking ways. */
public class FMembers {
  /** Is removed. */
  public int pubGone;

  /** Is boxed soon. */
  public Integer boxF;

  /** Creates it. */
  public FMembers() {}

  /**
   * Is removed.
   *
   * @param a the value
   */
  public FMembers(int a) {}

  /** Is removed. */
  public static void statGone() {}

  /** Is public now. */
  public void toPkg() {}

  /**
   * Returns an int.
   *
   * @return the value
   */
  public int retInt() {
    return 0;
  }

  /**
   * Takes an int.
   *
   * @param a the value
   */
  public void parInt(int a) {}

  /** Is protected now. */
  private static class ProtN {
    /** Creates it. */
    public ProtN() {}
  }
}
