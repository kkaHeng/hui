package com.kkaheng.ui.factory;

import android.content.Context;

import com.kkaheng.ui.ref.ViewReference;

public interface ViewFactory <U extends ViewReference<?, ?>> {

    U create(Context context);

}
