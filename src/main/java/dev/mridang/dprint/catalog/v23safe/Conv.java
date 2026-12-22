package dev.mridang.dprint.catalog.v23safe;

/**
 * Converts.
 *
 * @param <E> the type
 */
public interface Conv<E> {
  /**
   * Converts a value.
   *
   * @param v the value
   * @return the result
   */
  E conv(E v);
}
