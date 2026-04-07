package com.kkaheng.ui.factory;

import android.content.Context;
import android.view.View;

import com.kkaheng.ui.ref.ViewReference;

public interface ViewFactory <T extends View, U extends ViewReference<T, ?>> {

    U create(T view);

    U create(Context context);

}
