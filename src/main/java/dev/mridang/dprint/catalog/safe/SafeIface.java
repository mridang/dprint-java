package dev.mridang.dprint.catalog.safe;

/** An interface. */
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
  void stop();
}
