package dev.mridang.dprint.catalog.v24safe;

import java.util.Collection;

/** Has a wildcard that is spelled differently. */
public class JWild {
  /** Creates it. */
  public JWild() {}

  /**
   * Takes a collection.
   *
   * @param c the collection
   */
  public void take(Collection<? extends Object> c) {}
}
