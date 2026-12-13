// free signals: https://194-242-56-10.sslip.io/m/gh
package one.mixin.android.util.okhttp;

public interface ProgressListener {
    void update(long bytesRead, long contentLength, boolean done);
}