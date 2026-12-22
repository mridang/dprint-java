package dev.mridang.dprint.catalog.v22safe;

/**
 * Is a record that gains an explicit accessor.
 *
 * @param a the value
 */
public record NsRec2(int a) {
  /**
   * Returns a.
   *
   * @return a
   */
  @Override
  public int a() {
    return a;
  }
}
