package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.util.Preconditions;

public abstract class DrawableResource implements Resource, Initializable {
    protected final Drawable drawable;

    public DrawableResource(Drawable drawable2) {
        this.drawable = (Drawable) Preconditions.checkNotNull(drawable2);
    }

    public final Drawable get() {
        Drawable.ConstantState constantState = this.drawable.getConstantState();
        if (constantState == null) {
            return this.drawable;
        }
        return constantState.newDrawable();
    }

    public void initialize() {
        Drawable drawable2 = this.drawable;
        if (drawable2 instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable2).getBitmap().prepareToDraw();
        } else if (drawable2 instanceof GifDrawable) {
            ((GifDrawable) drawable2).getFirstFrame().prepareToDraw();
        }
    }
}
