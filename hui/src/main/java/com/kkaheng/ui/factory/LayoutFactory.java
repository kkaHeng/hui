package com.kkaheng.ui.factory;

import android.view.ViewGroup;

import com.kkaheng.ui.ref.ViewGroupReference;

public interface LayoutFactory <T extends ViewGroup, U extends ViewGroupReference<T,?>> extends ViewFactory<T, U> {
}
