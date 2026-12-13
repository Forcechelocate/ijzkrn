// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package one.mixin.android.widget.gallery.listener;

import android.net.Uri;

import androidx.annotation.NonNull;

import java.util.List;

public interface OnSelectedListener {
    void onSelected(@NonNull List<Uri> uriList, @NonNull List<String> pathList);
}
