package com.kkaheng.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.kkaheng.ui.factory.LayoutFactory;
import com.kkaheng.ui.factory.ViewFactory;
import com.kkaheng.ui.ref.TextViewReference;
import com.kkaheng.ui.ref.ViewGroupReference;
import com.kkaheng.ui.ref.ViewReference;
import com.kkaheng.ui.util.HuiMod;

import java.util.Objects;

public interface HUI extends HuiMod {

    public static final ViewFactory<TextViewReference<TextView, ?>> TEXT = ctx -> {
        return new TextViewReference<>(new TextView(ctx));
    };

    default <T extends View, R extends ViewReference<T, R>> T view(T view, Method<R> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        method.call((R) new ViewReference<>(view));
        return view;
    }

    default <T extends ViewGroup, R extends ViewGroupReference<T, R>> T layout(T layout, Method<R> method) {
        Objects.requireNonNull(layout, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        method.call((R) new ViewGroupReference<>(layout));
        return layout;
    }

    default <T extends View, R extends ViewReference<T, R>> T view(Class<T> clazz, Method<R> method) {
        try {
            Context ctx = Objects.requireNonNull(getContext(), "上下文为空，请重写 getContext() 返回合适的上下文");
            return view(Objects.requireNonNull(clazz, "组件类为空").getConstructor(Context.class).newInstance(ctx), method);
        } catch(Exception e) {
            throw new RuntimeException("实例化组件失败：" + clazz.getName(), e);
        }
    }

    default <T extends ViewGroup, R extends ViewGroupReference<T, R>> T layout(Class<T> clazz, Method<R> method) {
        try {
            Context ctx = Objects.requireNonNull(getContext(), "上下文为空，请重写 getContext() 返回合适的上下文");
            return layout(Objects.requireNonNull(clazz, "组件类为空").getConstructor(Context.class).newInstance(ctx), method);
        } catch(Exception e) {
            throw new RuntimeException("实例化组件失败：" + clazz.getName(), e);
        }
    }

    default <T extends View, R extends ViewReference<T, R>> T view(ViewFactory<R> factory, Method<R> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        R ref = factory.create(Objects.requireNonNull(getContext(), "上下文为空，请重写 getContext() 返回合适的上下文"));
        method.call(ref);
        return ref.ref;
    }

    default <T extends ViewGroup, R extends ViewGroupReference<T, R>> T layout(LayoutFactory<R> factory, Method<R> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        R ref = factory.create(Objects.requireNonNull(getContext(), "上下文为空，请重写 getContext() 返回合适的上下文"));
        method.call(ref);
        return ref.ref;
    }

}
