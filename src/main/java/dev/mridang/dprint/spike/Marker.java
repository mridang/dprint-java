package dev.mridang.dprint.spike;

/** Top-level interface that gets a method removed. */
public interface Marker {
  /**
   * Stays.
   *
   * @return the id
   */
  int id();

  /** Removed. */
  void reset();
}
