package com.kkaheng.ui.ref;

import android.widget.TextView;

public class TextViewReference <T extends TextView, R extends TextViewReference<T, R>> extends ViewReference<T, R> {

    public TextViewReference(T view) {
        super(view);
    }

    public R text(CharSequence text) {
    	ref.setText(text);
        return self();
    }

}
