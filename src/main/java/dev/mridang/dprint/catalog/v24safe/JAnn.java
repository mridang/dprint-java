package dev.mridang.dprint.catalog.v24safe;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/** An annotation whose element gains a default. */
@Retention(RetentionPolicy.RUNTIME)
public @interface JAnn {
  /**
   * The name.
   *
   * @return the name
   */
  String name() default "x";
}
