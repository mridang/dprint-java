package dev.mridang.dprint.catalog.v23safe;

/**
 * Is a point.
 *
 * @param x the x
 * @param y the y
 */
public record Pt(int x, int y) {
  /** Is the origin. */
  public static final Pt ORIGIN = new Pt(0, 0);
}
