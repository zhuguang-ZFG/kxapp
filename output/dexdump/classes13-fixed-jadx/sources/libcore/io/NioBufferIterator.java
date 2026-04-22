package libcore.io;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class NioBufferIterator extends BufferIterator {
    private final long address;
    private final MemoryMappedFile file;
    private final int length;
    private int position;
    private final boolean swap;

    NioBufferIterator(MemoryMappedFile file, long address, int length, boolean swap) {
        file.checkNotClosed();
        this.file = file;
        this.address = address;
        if (length < 0) {
            throw new IllegalArgumentException("length < 0");
        }
        if (Long.compareUnsigned(address, (-1) - ((long) length)) > 0) {
            throw new IllegalArgumentException("length " + length + " would overflow 64-bit address space");
        }
        this.length = length;
        this.swap = swap;
    }

    @Override // libcore.io.BufferIterator
    public void seek(int offset) {
        this.position = offset;
    }

    @Override // libcore.io.BufferIterator
    public void skip(int byteCount) {
        this.position += byteCount;
    }

    @Override // libcore.io.BufferIterator
    public int pos() {
        return this.position;
    }

    @Override // libcore.io.BufferIterator
    public void readByteArray(byte[] bytes, int arrayOffset, int byteCount) {
        checkArrayBounds(arrayOffset, bytes.length, byteCount);
        this.file.checkNotClosed();
        checkReadBounds(this.position, this.length, byteCount);
        Memory.peekByteArray(this.address + ((long) this.position), bytes, arrayOffset, byteCount);
        this.position += byteCount;
    }

    @Override // libcore.io.BufferIterator
    public byte readByte() {
        this.file.checkNotClosed();
        checkReadBounds(this.position, this.length, 1);
        byte result = Memory.peekByte(this.address + ((long) this.position));
        this.position++;
        return result;
    }

    @Override // libcore.io.BufferIterator
    public int readInt() {
        this.file.checkNotClosed();
        checkReadBounds(this.position, this.length, 4);
        int result = Memory.peekInt(this.address + ((long) this.position), this.swap);
        this.position += 4;
        return result;
    }

    @Override // libcore.io.BufferIterator
    public void readIntArray(int[] ints, int arrayOffset, int intCount) {
        checkArrayBounds(arrayOffset, ints.length, intCount);
        this.file.checkNotClosed();
        int byteCount = intCount * 4;
        checkReadBounds(this.position, this.length, byteCount);
        Memory.peekIntArray(this.address + ((long) this.position), ints, arrayOffset, intCount, this.swap);
        this.position += byteCount;
    }

    @Override // libcore.io.BufferIterator
    public void readLongArray(long[] longs, int arrayOffset, int longCount) {
        checkArrayBounds(arrayOffset, longs.length, longCount);
        this.file.checkNotClosed();
        int byteCount = longCount * 8;
        checkReadBounds(this.position, this.length, byteCount);
        Memory.peekLongArray(this.address + ((long) this.position), longs, arrayOffset, longCount, this.swap);
        this.position += byteCount;
    }

    @Override // libcore.io.BufferIterator
    public short readShort() {
        this.file.checkNotClosed();
        checkReadBounds(this.position, this.length, 2);
        short result = Memory.peekShort(this.address + ((long) this.position), this.swap);
        this.position += 2;
        return result;
    }

    private static void checkReadBounds(int position, int length, int byteCount) {
        if (position < 0 || byteCount < 0) {
            throw new IndexOutOfBoundsException("Invalid read args: position=" + position + ", byteCount=" + byteCount);
        }
        int finalReadPos = position + byteCount;
        if (finalReadPos < 0 || finalReadPos > length) {
            throw new IndexOutOfBoundsException("Read outside range: position=" + position + ", byteCount=" + byteCount + ", length=" + length);
        }
    }

    private static void checkArrayBounds(int arrayOffset, int arrayLength, int count) {
        if (arrayOffset < 0 || count < 0) {
            throw new IndexOutOfBoundsException("Invalid args: arrayOffset=" + arrayOffset + ", count=" + count);
        }
        int targetPos = arrayOffset + count;
        if (targetPos < 0 || targetPos > arrayLength) {
            throw new IndexOutOfBoundsException("Write outside range: arrayLength=" + arrayLength + ", arrayOffset=" + arrayOffset + ", count=" + count);
        }
    }
}
