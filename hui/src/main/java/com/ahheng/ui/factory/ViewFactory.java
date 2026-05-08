package com.ahheng.ui.factory;

import android.content.Context;
import android.view.View;

import com.ahheng.ui.ref.ViewReference;

public interface ViewFactory <T extends View, U extends ViewReference<T, ?>> {

    U create(T view);

    U create(Context context);

}
