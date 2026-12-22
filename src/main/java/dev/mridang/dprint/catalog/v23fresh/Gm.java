package dev.mridang.dprint.catalog.v23fresh;

import java.util.List;

/** Has generic methods. */
public class Gm {
  /** Creates it. */
  public Gm() {}

  /**
   * Takes a value.
   *
   * @param <T> the type
   * @param a the value
   */
  public <T> void gm(T a) {}

  /**
   * Takes a bound value.
   *
   * @param <T> the type
   * @param a the value
   */
  public <T> void bound(T a) {}

  /**
   * Takes a list.
   *
   * @param l the list
   */
  public void nar(List<? extends Object> l) {}

  /**
   * Returns a list.
   *
   * @return the list
   */
  public List<Object> get() {
    return null;
  }
}
