package com.kkaheng.ui;

import com.kkaheng.ui.ref.ViewReference;

public interface Method <T extends ViewReference<?>> {

    void call(T ref);

    default void dp2px() {}

}
