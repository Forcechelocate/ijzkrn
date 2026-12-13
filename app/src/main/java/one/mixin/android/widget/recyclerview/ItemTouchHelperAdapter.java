// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package one.mixin.android.widget.recyclerview;

public interface ItemTouchHelperAdapter {

    boolean onItemMove(int fromPosition, int toPosition);

    void onItemDismiss(int position);
}