package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import n.h;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class e extends b implements Menu {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0.a f3406d;

    public e(Context context, b0.a aVar) {
        super(context);
        if (aVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f3406d = aVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i5) {
        return c(this.f3406d.add(i5));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i5, int i6, int i7, int i8) {
        return c(this.f3406d.add(i5, i6, i7, i8));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i5, int i6, int i7, CharSequence charSequence) {
        return c(this.f3406d.add(i5, i6, i7, charSequence));
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return c(this.f3406d.add(charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i5, int i6, int i7, ComponentName componentName, Intent[] intentArr, Intent intent, int i8, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f3406d.addIntentOptions(i5, i6, i7, componentName, intentArr, intent, i8, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i9 = 0; i9 < length; i9++) {
                menuItemArr[i9] = c(menuItemArr2[i9]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i5) {
        return d(this.f3406d.addSubMenu(i5));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i5, int i6, int i7, int i8) {
        return d(this.f3406d.addSubMenu(i5, i6, i7, i8));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i5, int i6, int i7, CharSequence charSequence) {
        return d(this.f3406d.addSubMenu(i5, i6, i7, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return d(this.f3406d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public final void close() {
        this.f3406d.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i5) {
        return c(this.f3406d.findItem(i5));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i5) {
        return c(this.f3406d.getItem(i5));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f3406d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i5, KeyEvent keyEvent) {
        return this.f3406d.isShortcutKey(i5, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i5, int i6) {
        return this.f3406d.performIdentifierAction(i5, i6);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i5, KeyEvent keyEvent, int i6) {
        return this.f3406d.performShortcut(i5, keyEvent, i6);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i5, boolean z5, boolean z6) {
        this.f3406d.setGroupCheckable(i5, z5, z6);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i5, boolean z5) {
        this.f3406d.setGroupEnabled(i5, z5);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i5, boolean z5) {
        this.f3406d.setGroupVisible(i5, z5);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z5) {
        this.f3406d.setQwertyMode(z5);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f3406d.size();
    }

    @Override // android.view.Menu
    public final void clear() {
        h hVar = (h) this.f3393b;
        if (hVar != null) {
            hVar.clear();
        }
        h hVar2 = (h) this.f3394c;
        if (hVar2 != null) {
            hVar2.clear();
        }
        this.f3406d.clear();
    }

    @Override // android.view.Menu
    public final void removeGroup(int i5) {
        if (((h) this.f3393b) != null) {
            int i6 = 0;
            while (true) {
                h hVar = (h) this.f3393b;
                if (i6 >= hVar.f3928d) {
                    break;
                }
                if (((b0.b) hVar.h(i6)).getGroupId() == i5) {
                    ((h) this.f3393b).i(i6);
                    i6--;
                }
                i6++;
            }
        }
        this.f3406d.removeGroup(i5);
    }

    @Override // android.view.Menu
    public final void removeItem(int i5) {
        if (((h) this.f3393b) != null) {
            int i6 = 0;
            while (true) {
                h hVar = (h) this.f3393b;
                if (i6 >= hVar.f3928d) {
                    break;
                }
                if (((b0.b) hVar.h(i6)).getItemId() == i5) {
                    ((h) this.f3393b).i(i6);
                    break;
                }
                i6++;
            }
        }
        this.f3406d.removeItem(i5);
    }
}
