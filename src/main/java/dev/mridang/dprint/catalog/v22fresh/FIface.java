package dev.mridang.dprint.catalog.v22fresh;

/** Is an interface that loses methods. */
public interface FIface {
  /** Stays. */
  void keep();

  /**
   * Is a default method.
   *
   * @return one
   */
  default int def() {
    return 1;
  }
}
