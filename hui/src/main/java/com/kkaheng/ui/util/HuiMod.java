package com.kkaheng.ui.util;

import android.content.Context;

public interface HuiMod {

    default Context getContext() {
        if (this instanceof Context) {
            return (Context) this;
        }
        return null;
    }

}
