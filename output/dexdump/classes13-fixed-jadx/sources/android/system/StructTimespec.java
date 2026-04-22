package android.system;

import libcore.util.Objects;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class StructTimespec implements Comparable<StructTimespec> {
    public final long tv_nsec;
    public final long tv_sec;

    public StructTimespec(long tv_sec, long tv_nsec) {
        this.tv_sec = tv_sec;
        this.tv_nsec = tv_nsec;
        if (tv_nsec < 0 || tv_nsec > 999999999) {
            throw new IllegalArgumentException("tv_nsec value " + tv_nsec + " is not in [0, 999999999]");
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(StructTimespec other) {
        long j = this.tv_sec;
        long j2 = other.tv_sec;
        if (j > j2) {
            return 1;
        }
        if (j < j2) {
            return -1;
        }
        long j3 = this.tv_nsec;
        long j4 = other.tv_nsec;
        if (j3 > j4) {
            return 1;
        }
        return j3 < j4 ? -1 : 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        StructTimespec that = (StructTimespec) o;
        if (this.tv_sec == that.tv_sec && this.tv_nsec == that.tv_nsec) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j = this.tv_sec;
        int result = (int) (j ^ (j >>> 32));
        long j2 = this.tv_nsec;
        return (result * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return Objects.toString(this);
    }
}
