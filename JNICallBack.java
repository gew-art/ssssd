package load.tencent.lib.transfer;

public class JNICallBack {
    public static native String setac();

    public static native void setacspeed(int i);

    static {
        System.loadLibrary("weibosdkcored");
    }
}