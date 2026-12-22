package dev.mridang.dprint.catalog.safe;

/** Is an interface. */
public interface SafeIface {
  /** Runs. */
  default void run() {}

  /** Pauses. */
  default void pause() {}

  /**
   * Makes one.
   *
   * @return the instance
   */
  static SafeIface make() {
    return null;
  }

  /** Stops. */
  default void stop() {}
}
