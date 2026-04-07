package com.kkaheng.ui.factory;

import android.view.ViewGroup;

import com.kkaheng.ui.ref.ViewGroupReference;

public interface LayoutFactory <T extends ViewGroupReference<?,?>> extends ViewFactory<T> {
}
