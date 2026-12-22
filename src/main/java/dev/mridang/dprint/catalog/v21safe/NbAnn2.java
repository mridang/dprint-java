package dev.mridang.dprint.catalog.v21safe;

/** Is an annotation whose element gains a default. */
public @interface NbAnn2 {
  /**
   * Is a value.
   *
   * @return the value
   */
  String a() default "";
}
