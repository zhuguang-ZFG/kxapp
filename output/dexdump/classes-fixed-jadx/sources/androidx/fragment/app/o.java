package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f1353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f1354b;

        public a(Animator animator) {
            this.f1353a = null;
            this.f1354b = animator;
        }

        public a(Animation animation) {
            this.f1353a = animation;
            this.f1354b = null;
        }
    }

    public static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewGroup f1355a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final View f1356c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1357d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1358e;
        public boolean f;

        public b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f = true;
            this.f1355a = viewGroup;
            this.f1356c = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public final boolean getTransformation(long j5, Transformation transformation) {
            this.f = true;
            if (this.f1357d) {
                return !this.f1358e;
            }
            if (!super.getTransformation(j5, transformation)) {
                this.f1357d = true;
                g0.n.a(this.f1355a, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public final boolean getTransformation(long j5, Transformation transformation, float f) {
            this.f = true;
            if (this.f1357d) {
                return !this.f1358e;
            }
            if (!super.getTransformation(j5, transformation, f)) {
                this.f1357d = true;
                g0.n.a(this.f1355a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z5 = this.f1357d;
            ViewGroup viewGroup = this.f1355a;
            if (z5 || !this.f) {
                viewGroup.endViewTransition(this.f1356c);
                this.f1358e = true;
            } else {
                this.f = false;
                viewGroup.post(this);
            }
        }
    }

    public static a a(Context context, Fragment fragment, boolean z5, boolean z6) {
        int exitAnim;
        int nextTransition = fragment.getNextTransition();
        if (z6) {
            if (z5) {
                exitAnim = fragment.getPopEnterAnim();
            } else {
                exitAnim = fragment.getPopExitAnim();
            }
        } else if (z5) {
            exitAnim = fragment.getEnterAnim();
        } else {
            exitAnim = fragment.getExitAnim();
        }
        boolean z7 = false;
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            fragment.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z5, exitAnim);
        if (animationOnCreateAnimation != null) {
            return new a(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z5, exitAnim);
        if (animatorOnCreateAnimator != null) {
            return new a(animatorOnCreateAnimator);
        }
        if (exitAnim == 0 && nextTransition != 0) {
            if (nextTransition != 4097) {
                if (nextTransition != 4099) {
                    if (nextTransition != 8194) {
                        exitAnim = -1;
                    } else if (z5) {
                        exitAnim = R.animator.fragment_close_enter;
                    } else {
                        exitAnim = R.animator.fragment_close_exit;
                    }
                } else if (z5) {
                    exitAnim = R.animator.fragment_fade_enter;
                } else {
                    exitAnim = R.animator.fragment_fade_exit;
                }
            } else if (z5) {
                exitAnim = R.animator.fragment_open_enter;
            } else {
                exitAnim = R.animator.fragment_open_exit;
            }
        }
        if (exitAnim != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(exitAnim));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, exitAnim);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                    z7 = true;
                } catch (Resources.NotFoundException e5) {
                    throw e5;
                } catch (RuntimeException unused) {
                }
            }
            if (!z7) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, exitAnim);
                    if (animatorLoadAnimator != null) {
                        return new a(animatorLoadAnimator);
                    }
                } catch (RuntimeException e6) {
                    if (!zEquals) {
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, exitAnim);
                        if (animationLoadAnimation2 != null) {
                            return new a(animationLoadAnimation2);
                        }
                    } else {
                        throw e6;
                    }
                }
            }
        }
        return null;
    }
}
