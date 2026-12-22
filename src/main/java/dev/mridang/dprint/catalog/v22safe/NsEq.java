package dev.mridang.dprint.catalog.v22safe;

/** Has no equality. */
public class NsEq {
  /** Creates it. */
  public NsEq() {}

  /**
   * Compares.
   *
   * @param o the other
   * @return whether equal
   */
  @Override
  public boolean equals(Object o) {
    return o instanceof NsEq;
  }

  /**
   * Hashes.
   *
   * @return the hash
   */
  @Override
  public int hashCode() {
    return 1;
  }
}
