package dev.mridang.dprint.catalog.safe;

/**
 * Is a record.
 *
 * @param a the component
 */
public record SafeRec(int a) {
  /**
   * Makes one.
   *
   * @return the record
   */
  public static SafeRec zero() {
    return new SafeRec(0);
  }
}
