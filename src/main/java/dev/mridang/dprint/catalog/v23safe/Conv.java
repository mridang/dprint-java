package dev.mridang.dprint.catalog.v23safe;

/**
 * Converts.
 *
 * @param <T> the type
 */
public interface Conv<T> {
  /**
   * Converts a value.
   *
   * @param v the value
   * @return the result
   */
  T conv(T v);
}
