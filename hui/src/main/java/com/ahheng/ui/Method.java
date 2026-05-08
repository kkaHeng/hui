package com.ahheng.ui;

import com.ahheng.ui.ref.ViewReference;

public interface Method <T extends ViewReference<?,?>> {

    void call(T ref);

}
