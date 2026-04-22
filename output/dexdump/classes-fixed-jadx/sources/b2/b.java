package b2;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import w4.e0;
import w4.f0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1902a;

    @Override // w4.e0
    public final String a(byte[] bArr) {
        return ((Charset) this.f1902a).newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bArr)).toString();
    }

    @Override // w4.e0
    public final boolean b(String str) {
        CharsetEncoder charsetEncoderNewEncoder = ((Charset) this.f1902a).newEncoder();
        charsetEncoderNewEncoder.onMalformedInput(CodingErrorAction.REPORT);
        charsetEncoderNewEncoder.onUnmappableCharacter(CodingErrorAction.REPORT);
        return charsetEncoderNewEncoder.canEncode(str);
    }

    @Override // w4.e0
    public final ByteBuffer c(String str) {
        CharsetEncoder charsetEncoderNewEncoder = ((Charset) this.f1902a).newEncoder();
        charsetEncoderNewEncoder.onMalformedInput(CodingErrorAction.REPORT);
        charsetEncoderNewEncoder.onUnmappableCharacter(CodingErrorAction.REPORT);
        CharBuffer charBufferWrap = CharBuffer.wrap(str);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((str.length() + 1) / 2) + str.length());
        while (true) {
            if (charBufferWrap.remaining() <= 0) {
                break;
            }
            CoderResult coderResultEncode = charsetEncoderNewEncoder.encode(charBufferWrap, byteBufferAllocate, true);
            if (!coderResultEncode.isUnmappable() && !coderResultEncode.isMalformed()) {
                if (!coderResultEncode.isOverflow()) {
                    if (coderResultEncode.isUnderflow()) {
                        charsetEncoderNewEncoder.flush(byteBufferAllocate);
                        break;
                    }
                } else {
                    byteBufferAllocate = f0.c(byteBufferAllocate, 0);
                }
            } else {
                if (coderResultEncode.length() * 6 > byteBufferAllocate.remaining()) {
                    byteBufferAllocate = f0.c(byteBufferAllocate, (coderResultEncode.length() * 6) + byteBufferAllocate.position());
                }
                for (int i5 = 0; i5 < coderResultEncode.length(); i5++) {
                    f0.a(byteBufferAllocate, charBufferWrap.get());
                }
            }
        }
        byteBufferAllocate.limit(byteBufferAllocate.position());
        byteBufferAllocate.rewind();
        return byteBufferAllocate;
    }
}
