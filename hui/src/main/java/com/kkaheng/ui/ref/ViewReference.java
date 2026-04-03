package com.kkaheng.ui.ref;

import android.view.View;

public class ViewReference <T extends View> {

    public final T ref;

    public ViewReference(T ref) {
        if (ref == null) {
            throw new NullPointerException("组件引用为空");
        }
        this.ref = ref;
    }

    public ViewReference<T> id(int id) {
    	ref.setId(id);
        return this;
    }

}
