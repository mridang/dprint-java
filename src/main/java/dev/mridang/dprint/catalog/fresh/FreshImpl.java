package dev.mridang.dprint.catalog.fresh;

/** Stops being comparable. */
public class FreshImpl implements Comparable<FreshImpl> {
  /** Creates it. */
  public FreshImpl() {}

  @Override
  public int compareTo(FreshImpl o) {
    return 0;
  }
}
