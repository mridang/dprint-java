package dev.mridang.dprint.catalog.v21safe;

/** Is an enum with a value. */
public enum NbEnum {
  /** The a. */
  A(2);

  private final int v;

  NbEnum(int v) {
    this.v = v;
  }

  /**
   * Gets the value.
   *
   * @return the value
   */
  public int value() {
    return v;
  }
}
