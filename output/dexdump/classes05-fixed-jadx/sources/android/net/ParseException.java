package android.net;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class ParseException extends RuntimeException {
    public String response;

    public ParseException(String response) {
        super(response);
        this.response = response;
    }

    public ParseException(String response, Throwable cause) {
        super(response, cause);
        this.response = response;
    }
}
