package com.kvenjoy.kdraw.svg;

import java.io.PrintWriter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class Rect {
    public int bottom;
    public int left;
    public int right;
    public int top;

    public static final class UnflattenHelper {
        private static final Pattern FLATTENED_PATTERN = Pattern.compile("(-?\\d+) (-?\\d+) (-?\\d+) (-?\\d+)");

        private UnflattenHelper() {
        }

        public static Matcher getMatcher(String str) {
            return FLATTENED_PATTERN.matcher(str);
        }
    }

    public Rect() {
    }

    public Rect(int i5, int i6, int i7, int i8) {
        this.left = i5;
        this.top = i6;
        this.right = i7;
        this.bottom = i8;
    }

    public Rect(Rect rect) {
        if (rect == null) {
            this.bottom = 0;
            this.right = 0;
            this.top = 0;
            this.left = 0;
            return;
        }
        this.left = rect.left;
        this.top = rect.top;
        this.right = rect.right;
        this.bottom = rect.bottom;
    }

    public static boolean intersects(Rect rect, Rect rect2) {
        return rect.left < rect2.right && rect2.left < rect.right && rect.top < rect2.bottom && rect2.top < rect.bottom;
    }

    public static Rect unflattenFromString(String str) {
        Matcher matcher = UnflattenHelper.getMatcher(str);
        if (matcher.matches()) {
            return new Rect(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)));
        }
        return null;
    }

    public final int centerX() {
        return (this.left + this.right) >> 1;
    }

    public final int centerY() {
        return (this.top + this.bottom) >> 1;
    }

    public boolean contains(int i5, int i6) {
        int i7;
        int i8;
        int i9 = this.left;
        int i10 = this.right;
        return i9 < i10 && (i7 = this.top) < (i8 = this.bottom) && i5 >= i9 && i5 < i10 && i6 >= i7 && i6 < i8;
    }

    public boolean contains(int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11 = this.left;
        int i12 = this.right;
        return i11 < i12 && (i9 = this.top) < (i10 = this.bottom) && i11 <= i5 && i9 <= i6 && i12 >= i7 && i10 >= i8;
    }

    public boolean contains(Rect rect) {
        int i5;
        int i6;
        int i7 = this.left;
        int i8 = this.right;
        return i7 < i8 && (i5 = this.top) < (i6 = this.bottom) && i7 <= rect.left && i5 <= rect.top && i8 >= rect.right && i6 >= rect.bottom;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Rect.class != obj.getClass()) {
            return false;
        }
        Rect rect = (Rect) obj;
        return this.left == rect.left && this.top == rect.top && this.right == rect.right && this.bottom == rect.bottom;
    }

    public final float exactCenterX() {
        return (this.left + this.right) * 0.5f;
    }

    public final float exactCenterY() {
        return (this.top + this.bottom) * 0.5f;
    }

    public String flattenToString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.left);
        sb.append(' ');
        sb.append(this.top);
        sb.append(' ');
        sb.append(this.right);
        sb.append(' ');
        sb.append(this.bottom);
        return sb.toString();
    }

    public int hashCode() {
        return (((((this.left * 31) + this.top) * 31) + this.right) * 31) + this.bottom;
    }

    public final int height() {
        return this.bottom - this.top;
    }

    public void inset(int i5, int i6) {
        this.left += i5;
        this.top += i6;
        this.right -= i5;
        this.bottom -= i6;
    }

    public void inset(int i5, int i6, int i7, int i8) {
        this.left += i5;
        this.top += i6;
        this.right -= i7;
        this.bottom -= i8;
    }

    public void inset(Rect rect) {
        this.left += rect.left;
        this.top += rect.top;
        this.right -= rect.right;
        this.bottom -= rect.bottom;
    }

    public boolean intersect(int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12 = this.left;
        if (i12 >= i7 || i5 >= (i9 = this.right) || (i10 = this.top) >= i8 || i6 >= (i11 = this.bottom)) {
            return false;
        }
        if (i12 < i5) {
            this.left = i5;
        }
        if (i10 < i6) {
            this.top = i6;
        }
        if (i9 > i7) {
            this.right = i7;
        }
        if (i11 <= i8) {
            return true;
        }
        this.bottom = i8;
        return true;
    }

    public boolean intersect(Rect rect) {
        return intersect(rect.left, rect.top, rect.right, rect.bottom);
    }

    public boolean intersects(int i5, int i6, int i7, int i8) {
        return this.left < i7 && i5 < this.right && this.top < i8 && i6 < this.bottom;
    }

    public final boolean isEmpty() {
        return this.left >= this.right || this.top >= this.bottom;
    }

    public void offset(int i5, int i6) {
        this.left += i5;
        this.top += i6;
        this.right += i5;
        this.bottom += i6;
    }

    public void offsetTo(int i5, int i6) {
        this.right = (i5 - this.left) + this.right;
        this.bottom = (i6 - this.top) + this.bottom;
        this.left = i5;
        this.top = i6;
    }

    public void printShortString(PrintWriter printWriter) {
        printWriter.print('[');
        printWriter.print(this.left);
        printWriter.print(',');
        printWriter.print(this.top);
        printWriter.print("][");
        printWriter.print(this.right);
        printWriter.print(',');
        printWriter.print(this.bottom);
        printWriter.print(']');
    }

    public void scale(float f) {
        if (f != 1.0f) {
            this.left = (int) ((this.left * f) + 0.5f);
            this.top = (int) ((this.top * f) + 0.5f);
            this.right = (int) ((this.right * f) + 0.5f);
            this.bottom = (int) ((this.bottom * f) + 0.5f);
        }
    }

    public void set(int i5, int i6, int i7, int i8) {
        this.left = i5;
        this.top = i6;
        this.right = i7;
        this.bottom = i8;
    }

    public void set(Rect rect) {
        this.left = rect.left;
        this.top = rect.top;
        this.right = rect.right;
        this.bottom = rect.bottom;
    }

    public void setEmpty() {
        this.bottom = 0;
        this.top = 0;
        this.right = 0;
        this.left = 0;
    }

    public boolean setIntersect(Rect rect, Rect rect2) {
        int i5;
        int i6 = rect.left;
        if (i6 >= rect2.right || (i5 = rect2.left) >= rect.right || rect.top >= rect2.bottom || rect2.top >= rect.bottom) {
            return false;
        }
        this.left = Math.max(i6, i5);
        this.top = Math.max(rect.top, rect2.top);
        this.right = Math.min(rect.right, rect2.right);
        this.bottom = Math.min(rect.bottom, rect2.bottom);
        return true;
    }

    public void sort() {
        int i5 = this.left;
        int i6 = this.right;
        if (i5 > i6) {
            this.left = i6;
            this.right = i5;
        }
        int i7 = this.top;
        int i8 = this.bottom;
        if (i7 > i8) {
            this.top = i8;
            this.bottom = i7;
        }
    }

    public String toShortString() {
        return toShortString(new StringBuilder(32));
    }

    public String toShortString(StringBuilder sb) {
        sb.setLength(0);
        sb.append('[');
        sb.append(this.left);
        sb.append(',');
        sb.append(this.top);
        sb.append("][");
        sb.append(this.right);
        sb.append(',');
        sb.append(this.bottom);
        sb.append(']');
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Rect(");
        sb.append(this.left);
        sb.append(", ");
        sb.append(this.top);
        sb.append(" - ");
        sb.append(this.right);
        sb.append(", ");
        sb.append(this.bottom);
        sb.append(")");
        return sb.toString();
    }

    public void union(int i5, int i6) {
        if (i5 < this.left) {
            this.left = i5;
        } else if (i5 > this.right) {
            this.right = i5;
        }
        if (i6 < this.top) {
            this.top = i6;
        } else if (i6 > this.bottom) {
            this.bottom = i6;
        }
    }

    public void union(int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        if (i5 >= i7 || i6 >= i8) {
            return;
        }
        int i11 = this.left;
        int i12 = this.right;
        if (i11 >= i12 || (i9 = this.top) >= (i10 = this.bottom)) {
            this.left = i5;
            this.top = i6;
            this.right = i7;
        } else {
            if (i11 > i5) {
                this.left = i5;
            }
            if (i9 > i6) {
                this.top = i6;
            }
            if (i12 < i7) {
                this.right = i7;
            }
            if (i10 >= i8) {
                return;
            }
        }
        this.bottom = i8;
    }

    public void union(Rect rect) {
        union(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final int width() {
        return this.right - this.left;
    }
}
