package com.kkaheng.ui.util;

import android.content.Context;
import android.view.View;

public interface HuiMod {

    default Context getHuiContext() {
        if (this instanceof Context) {
            return (Context) this;
        }
        if (this instanceof View) {
            return ((View) this).getContext();
        }
        return null;
    }

}
