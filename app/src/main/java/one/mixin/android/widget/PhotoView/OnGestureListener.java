// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package one.mixin.android.widget.PhotoView;

interface OnGestureListener {

    void onDrag(float dx, float dy);

    void onFling(float startX, float startY, float velocityX,
                 float velocityY);

    void onScale(float scaleFactor, float focusX, float focusY);

}