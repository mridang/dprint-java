package dev.mridang.dprint.catalog.v21safe;

/** Holds nested types. */
public class NbNested {
  /** Creates it. */
  public NbNested() {}

  /** Is a listener. */
  public interface Listener {
    /** Fires. */
    void fire();
  }

  /** Is nested. */
  public static class In {
    /** Creates it. */
    public In() {}

    /** Is deeper. */
    public static class Deep {
      /** Creates it. */
      public Deep() {}
    }
  }
}
