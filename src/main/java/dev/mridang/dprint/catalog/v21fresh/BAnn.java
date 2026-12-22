package dev.mridang.dprint.catalog.v21fresh;

/** Is an annotation whose element is renamed. */
public @interface BAnn {
  /**
   * Is the name.
   *
   * @return the name
   */
  String title() default "";
}
