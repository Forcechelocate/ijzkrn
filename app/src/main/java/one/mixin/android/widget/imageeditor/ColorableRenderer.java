// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package one.mixin.android.widget.imageeditor;

import androidx.annotation.ColorInt;

/**
 * A renderer that can have its color changed.
 * <p>
 * For example, Lines and Text can change color.
 */
public interface ColorableRenderer extends Renderer {

  @ColorInt
  int getColor();

  void setColor(@ColorInt int color);
}
