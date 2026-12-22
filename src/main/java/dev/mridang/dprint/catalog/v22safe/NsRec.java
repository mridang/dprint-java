package dev.mridang.dprint.catalog.v22safe;

/**
 * Is a record that gains a compact constructor.
 *
 * @param a the first
 * @param b the second
 */
public record NsRec(int a, int b) {
  /** Validates. */
  public NsRec {
    if (a < 0) {
      throw new IllegalArgumentException();
    }
  }
}
