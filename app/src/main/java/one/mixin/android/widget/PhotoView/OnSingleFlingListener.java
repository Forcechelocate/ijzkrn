// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package one.mixin.android.widget.PhotoView;

import android.view.MotionEvent;

public interface OnSingleFlingListener {

    boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY);
}