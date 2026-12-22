package dev.mridang.dprint.catalog.safe;

/** Is an interface. */
public interface SafeIface {
  /** Runs. */
  void run();

  /** Stops. */
  default void stop() {}
}
