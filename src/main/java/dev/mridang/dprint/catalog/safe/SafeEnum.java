package dev.mridang.dprint.catalog.safe;

/** An enum. */
public enum SafeEnum {
  /** First. */
  A,
  /** Second. */
  B;

  /**
   * Labels it.
   *
   * @return the label
   */
  public String label() {
    return name();
  }
}
