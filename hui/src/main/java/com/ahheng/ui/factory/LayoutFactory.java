package com.ahheng.ui.factory;

import android.view.ViewGroup;

import com.ahheng.ui.ref.ViewGroupReference;

public interface LayoutFactory <T extends ViewGroup, U extends ViewGroupReference<T,?>> extends ViewFactory<T, U> {
}
