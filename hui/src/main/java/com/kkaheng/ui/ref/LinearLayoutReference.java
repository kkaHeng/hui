package com.kkaheng.ui.ref;

import android.widget.LinearLayout;

public class LinearLayoutReference <T extends LinearLayout, R extends LinearLayoutReference<T, R>> extends ViewGroupReference<T, R> {

    public LinearLayoutReference(T ref) {
        super(ref);
    }

    public R orientation(int orientation) {
    	ref.setOrientation(orientation);
        return self();
    }

    public R vertical() {
    	ref.setOrientation(LinearLayout.VERTICAL);
        return self();
    }

    public R horizontal() {
    	ref.setOrientation(LinearLayout.HORIZONTAL);
        return self();
    }

    public R gravity(int g) {
        ref.setGravity(g);
        return self();
    }

}
