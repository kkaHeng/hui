package com.kkaheng.ui.ref;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import com.kkaheng.ui.Method;
import com.kkaheng.ui.factory.LayoutFactory;
import com.kkaheng.ui.factory.ViewFactory;

import java.util.Objects;

public class ViewGroupReference<T extends ViewGroup, R extends ViewGroupReference<T, R>> extends ViewReference<T, R> {

    public ViewGroupReference(T ref) {
        super(ref);
    }

    public R view(View view) {
        ref.addView(view);
        return self();
    }

    public <U extends View, V extends ViewReference<U, V>> R view(U view, Method<V> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view);
        method.call((V) new ViewReference<>(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, V>> R layout(U view, Method<V> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view);
        method.call((V) new ViewGroupReference<>(view));
        return self();
    }

    public R view(View view, int index) {
        ref.addView(view, index);
        return self();
    }

    public <U extends View, V extends ViewReference<U, V>> R view(U view, int index, Method<V> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, index);
        method.call((V) new ViewReference<>(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, V>> R layout(U view, int index, Method<V> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, index);
        method.call((V) new ViewGroupReference<>(view));
        return self();
    }

    public R view(View view, ViewGroup.LayoutParams params) {
        ref.addView(view, params);
        return self();
    }

    public <U extends View, V extends ViewReference<U, V>> R view(U view, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, params);
        method.call((V) new ViewReference<>(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, V>> R layout(U view, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, params);
        method.call((V) new ViewGroupReference<>(view));
        return self();
    }

    public R view(View view, int index, ViewGroup.LayoutParams params) {
        ref.addView(view, index, params);
        return self();
    }

    public <U extends View, V extends ViewReference<U, V>> R view(U view, int index, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, index, params);
        method.call((V) new ViewReference<>(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, V>> R layout(U view, int index, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, index, params);
        method.call((V) new ViewGroupReference<>(view));
        return self();
    }

    public R view(View view, int width, int height) {
        ref.addView(view, width, height);
        return self();
    }

    public <U extends View, V extends ViewReference<U, V>> R view(U view, int width, int height, Method<V> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, width, height);
        method.call((V) new ViewReference<>(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, V>> R layout(U view, int width, int height, Method<V> method) {
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, width, height);
        method.call((V) new ViewGroupReference<>(view));
        return self();
    }

    public R view(Class<? extends View> clazz) {
        ref.addView(createView(clazz));
        return self();
    }

    public R view(Class<? extends View> clazz, int index) {
        ref.addView(createView(clazz), index);
        return self();
    }

    public <U extends View, V extends ViewReference<U, V>> R view(Class<U> clazz, Method<V> method) {
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view);
        method.call((V) new ViewReference<>(view));
        return self();
    }

    public <U extends View, V extends ViewReference<U, V>> R view(Class<U> clazz, int index, Method<V> method) {
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, index);
        method.call((V) new ViewReference<>(view));
        return self();
    }

    public R view(Class<? extends View> clazz, ViewGroup.LayoutParams params) {
        ref.addView(createView(clazz), params);
        return self();
    }

    public <U extends View, V extends ViewReference<U, V>> R view(Class<U> clazz, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, params);
        method.call((V) new ViewReference<>(view));
        return self();
    }

    public R view(Class<? extends View> clazz, int index, ViewGroup.LayoutParams params) {
        ref.addView(createView(clazz), index, params);
        return self();
    }

    public <U extends View, V extends ViewReference<U, V>> R view(Class<U> clazz, int index, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, index, params);
        method.call((V) new ViewReference<>(view));
        return self();
    }

    public R view(Class<? extends View> clazz, int width, int height) {
        ref.addView(createView(clazz), width, height);
        return self();
    }

    public <U extends View, V extends ViewReference<U, V>> R view(Class<U> clazz, int width, int height, Method<V> method) {
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, width, height);
        method.call((V) new ViewReference<>(view));
        return self();
    }

    public <U extends ViewGroup> R layout(Class<U> clazz) {
        ref.addView(createView(clazz));
        return self();
    }

    public <U extends ViewGroup> R layout(Class<U> clazz, int index) {
        ref.addView(createView(clazz), index);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, V>> R layout(Class<U> clazz, Method<V> method) {
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view);
        method.call((V) new ViewGroupReference<>(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, V>> R layout(Class<U> clazz, int index, Method<V> method) {
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, index);
        method.call((V) new ViewGroupReference<>(view));
        return self();
    }

    public <U extends ViewGroup> R layout(Class<U> clazz, ViewGroup.LayoutParams params) {
        ref.addView(createView(clazz), params);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, V>> R layout(Class<U> clazz, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, params);
        method.call((V) new ViewGroupReference<>(view));
        return self();
    }

    public <U extends ViewGroup> R layout(Class<U> clazz, int index, ViewGroup.LayoutParams params) {
        ref.addView(createView(clazz), index, params);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, V>> R layout(Class<U> clazz, int index, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, index, params);
        method.call((V) new ViewGroupReference<>(view));
        return self();
    }

    public <U extends ViewGroup> R layout(Class<U> clazz, int width, int height) {
        ref.addView(createView(clazz), width, height);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, V>> R layout(Class<U> clazz, int width, int height, Method<V> method) {
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, width, height);
        method.call((V) new ViewGroupReference<>(view));
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref);
        method.call(r);
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory) {
        Objects.requireNonNull(factory, "工厂为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref);
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, int index) {
        Objects.requireNonNull(factory, "工厂为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, index);
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, int index, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, index);
        method.call(r);
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, ViewGroup.LayoutParams params) {
        Objects.requireNonNull(factory, "工厂为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, params);
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, params);
        method.call(r);
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, int index, ViewGroup.LayoutParams params) {
        Objects.requireNonNull(factory, "工厂为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, index, params);
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, int index, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, index, params);
        method.call(r);
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, int width, int height) {
        Objects.requireNonNull(factory, "工厂为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, width, height);
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, int width, int height, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, width, height);
        method.call(r);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory) {
        Objects.requireNonNull(factory, "工厂为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref);
        method.call(r);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, int index) {
        Objects.requireNonNull(factory, "工厂为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, index);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, int index, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, index);
        method.call(r);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, ViewGroup.LayoutParams params) {
        Objects.requireNonNull(factory, "工厂为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, params);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, params);
        method.call(r);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, int index, ViewGroup.LayoutParams params) {
        Objects.requireNonNull(factory, "工厂为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, index, params);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, int index, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, index, params);
        method.call(r);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, int width, int height) {
        Objects.requireNonNull(factory, "工厂为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, width, height);
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, int width, int height, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        V r = factory.create(Objects.requireNonNull(getHuiContext(), "上下文为空，请重写 getHuiContext() 返回合适的上下文"));
        ref.addView(r.ref, width, height);
        method.call(r);
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, U view, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(method, "方法为空");
        Objects.requireNonNull(view, "组件为空");
        ref.addView(view);
        method.call(factory.create(view));
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, U view, int index, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, index);
        method.call(factory.create(view));
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, U view, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, params);
        method.call(factory.create(view));
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, U view, int index, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, index, params);
        method.call(factory.create(view));
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, U view, int width, int height, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, width, height);
        method.call(factory.create(view));
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, Class<? extends U> clazz, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view);
        method.call(factory.create(view));
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, Class<? extends U> clazz, int index, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, index);
        method.call(factory.create(view));
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, Class<? extends U> clazz, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, params);
        method.call(factory.create(view));
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, Class<? extends U> clazz, int index, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, index, params);
        method.call(factory.create(view));
        return self();
    }

    public <U extends View, V extends ViewReference<U, ?>> R view(ViewFactory<U, V> factory, Class<? extends U> clazz, int width, int height, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, width, height);
        method.call(factory.create(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, U view, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view);
        method.call(factory.create(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, U view, int index, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, index);
        method.call(factory.create(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, U view, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, params);
        method.call(factory.create(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, U view, int index, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, index, params);
        method.call(factory.create(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, U view, int width, int height, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(view, "组件为空");
        Objects.requireNonNull(method, "方法为空");
        ref.addView(view, width, height);
        method.call(factory.create(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, Class<? extends U> clazz, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view);
        method.call(factory.create(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, Class<? extends U> clazz, int index, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, index);
        method.call(factory.create(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, Class<? extends U> clazz, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, params);
        method.call(factory.create(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, Class<? extends U> clazz, int index, ViewGroup.LayoutParams params, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, index, params);
        method.call(factory.create(view));
        return self();
    }

    public <U extends ViewGroup, V extends ViewGroupReference<U, ?>> R layout(LayoutFactory<U, V> factory, Class<? extends U> clazz, int width, int height, Method<V> method) {
        Objects.requireNonNull(factory, "工厂为空");
        Objects.requireNonNull(clazz, "组件类为空");
        Objects.requireNonNull(method, "方法为空");
        U view = createView(clazz);
        ref.addView(view, width, height);
        method.call(factory.create(view));
        return self();
    }


    public R removeView(View view) {
        ref.removeView(view);
        return self();
    }

    public R removeViewAt(int index) {
        ref.removeViewAt(index);
        return self();
    }

    public R removeAllViews() {
        ref.removeAllViews();
        return self();
    }

    private <U extends View> U createView(Class<U> clazz) {
        Objects.requireNonNull(clazz, "组件类为空");
        try {
            return clazz.getConstructor(Context.class)
                    .newInstance(getHuiContext());
        } catch (Exception e) {
            throw new RuntimeException("实例化组件失败：" + clazz.getName(), e);
        }
    }

}
