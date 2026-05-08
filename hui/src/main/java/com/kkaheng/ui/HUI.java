package com.kkaheng.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.kkaheng.ui.factory.LayoutFactory;
import com.kkaheng.ui.factory.ViewFactory;
import com.kkaheng.ui.ref.LinearLayoutReference;
import com.kkaheng.ui.ref.TextViewReference;
import com.kkaheng.ui.ref.ViewGroupReference;
import com.kkaheng.ui.ref.ViewReference;
import com.kkaheng.ui.util.HuiMod;

import java.util.Objects;

public interface HUI extends HuiMod {

    ViewFactory<TextView, TextViewReference<TextView, ?>> TEXT = new ViewFactory<TextView, TextViewReference<TextView, ?>>() {
        @Override
        public TextViewReference<TextView, ?> create(TextView view) {
            return new TextViewReference<>(view);
        }

        @Override
        public TextViewReference<TextView, ?> create(Context context) {
            return new TextViewReference<>(new TextView(context));
        }
    };

    LayoutFactory<LinearLayout, LinearLayoutReference<LinearLayout, ?>> LINEAR = new LayoutFactory<LinearLayout, LinearLayoutReference<LinearLayout, ?>>() {
        @Override
        public LinearLayoutReference<LinearLayout, ?> create(LinearLayout view) {
            return new LinearLayoutReference<>(view);
        }

        @Override
        public LinearLayoutReference<LinearLayout, ?> create(Context context) {
            return new LinearLayoutReference<>(new LinearLayout(context));
        }
    };

    default <T extends View, V extends ViewReference<T, V>> T view(T view, Method<V> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        method.call((V) new ViewReference<>(view));
        return view;
    }

    default <T extends ViewGroup, V extends ViewGroupReference<T, V>> T layout(T layout, Method<V> method) {
        Objects.requireNonNull(layout, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        method.call((V) new ViewGroupReference<>(layout));
        return layout;
    }

    default <T extends View, V extends ViewReference<T, V>> T view(Class<T> clazz, Method<V> method) {
        try {
            Context ctx = Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文");
            return view(Objects.requireNonNull(clazz, "组件类为空").getConstructor(Context.class).newInstance(ctx), method);
        } catch(Exception e) {
            throw new RuntimeException("实例化组件失败：" + clazz.getName(), e);
        }
    }

    default <T extends ViewGroup, V extends ViewGroupReference<T, V>> T layout(Class<T> clazz, Method<V> method) {
        try {
            Context ctx = Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文");
            return layout(Objects.requireNonNull(clazz, "组件类为空").getConstructor(Context.class).newInstance(ctx), method);
        } catch(Exception e) {
            throw new RuntimeException("实例化组件失败：" + clazz.getName(), e);
        }
    }

    default <T extends View, V extends ViewReference<T,?>> T view(ViewFactory<T, V> factory, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V ref = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        method.call(ref);
        return ref.ref;
    }

    default <T extends ViewGroup, V extends ViewGroupReference<T,?>> T layout(LayoutFactory<T, V> factory, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V ref = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        method.call(ref);
        return ref.ref;
    }

    default <T extends View, V extends ViewReference<T,?>> T view(ViewFactory<T, V> factory, T view, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        method.call(factory.create(view));
        return view;
    }

    default <T extends ViewGroup, V extends ViewGroupReference<T,?>> T layout(LayoutFactory<T, V> factory, T view, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        method.call(factory.create(view));
        return view;
    }

    default <T extends View, V extends ViewReference<T,?>> T view(ViewFactory<T, V> factory, Class<? extends T> clazz, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        try {
            Context ctx = Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文");
            T view = clazz.getConstructor(Context.class).newInstance(ctx);
            method.call(factory.create(view));
            return view;
        } catch(Exception e) {
            throw new RuntimeException("实例化组件失败：" + clazz.getName(), e);
        }
    }

    default <T extends ViewGroup, V extends ViewGroupReference<T,?>> T layout(LayoutFactory<T, V> factory, Class<? extends T> clazz, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        try {
            Context ctx = Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文");
            T view = clazz.getConstructor(Context.class).newInstance(ctx);
            method.call(factory.create(view));
            return view;
        } catch(Exception e) {
            throw new RuntimeException("实例化组件失败：" + clazz.getName(), e);
        }
    }

}
