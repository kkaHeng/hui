package com.kkaheng.ui.ref;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;

import androidx.core.content.ContextCompat;

import com.kkaheng.ui.util.HuiMod;

import java.util.Objects;

public class ViewReference <T extends View, R extends ViewReference<T, R>> implements HuiMod {

    public final T ref;

    public ViewReference(T ref) {
        Objects.requireNonNull(ref, "组件为空");
        this.ref = ref;
    }

    public int id() {
        return ref.getId();
    }

    public R id(int id) {
        ref.setId(id);
        return self();
    }

    public R nextId() {
        return id(View.generateViewId());
    }

    public Object tag() {
        return ref.getTag();
    }

    public R tag(Object tag) {
        ref.setTag(tag);
        return self();
    }

    public R touchBackground() {
        ref.setBackground(getDrawable(android.R.attr.selectableItemBackground));
        return self();
    }

    public R touchForeground() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            ref.setForeground(getDrawable(android.R.attr.selectableItemBackground));
        }
        return self();
    }

    public R touchCircleBackground() {
        ref.setBackground(getDrawable(android.R.attr.selectableItemBackgroundBorderless));
        return self();
    }

    public R touchCircleForeground() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            ref.setForeground(getDrawable(android.R.attr.selectableItemBackgroundBorderless));
        }
        return self();
    }

    public R params(ViewGroup.LayoutParams params) {
        ref.setLayoutParams(params);
        return self();
    }

    public R alpha(float alpha) {
        ref.setAlpha(alpha);
        return self();
    }

    public R background(Drawable background) {
        ref.setBackground(background);
        return self();
    }

    public R background(int id) {
        return background(getDrawable(id));
    }

    public R backgroundColor(int color) {
        ref.setBackgroundColor(color);
        return self();
    }

    public R backgroundTint(ColorStateList list) {
        ref.setBackgroundTintList(list);
        return self();
    }

    public R backgroundTint(int color) {
        return backgroundTint(ColorStateList.valueOf(color));
    }

    public R foreground(Drawable foreground) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            ref.setForeground(foreground);
        }
        return self();
    }

    public R foreground(int id) {
        return foreground(getDrawable(id));
    }

    public R foregroundColor(int color) {
        return foreground(new ColorDrawable(color));
    }

    public R foregroundTint(ColorStateList list) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            ref.setForegroundTintList(list);
        }
        return self();
    }

    public R foregroundTint(int color) {
        return foregroundTint(ColorStateList.valueOf(color));
    }

    public R visibility(int visibility) {
        ref.setVisibility(visibility);
        return self();
    }

    public R visibility(boolean visible) {
        return visibility(visible ? View.VISIBLE : View.GONE);
    }

    public R visible() {
        return visibility(View.VISIBLE);
    }

    public R gone() {
        return visibility(View.GONE);
    }

    public R enabled(boolean enabled) {
        ref.setEnabled(enabled);
        return self();
    }

    public R onClick(View.OnClickListener listener) {
        ref.setOnClickListener(listener);
        return self();
    }

    public R onClick(boolean clickable) {
        ref.setClickable(clickable);
        return self();
    }

    public R onLongClick(View.OnLongClickListener listener) {
        ref.setOnLongClickListener(listener);
        return self();
    }

    public R onLongClick(boolean longClickable) {
        ref.setLongClickable(longClickable);
        return self();
    }

    public R onTouch(View.OnTouchListener listener) {
        ref.setOnTouchListener(listener);
        return self();
    }

    public R onFocusChange(View.OnFocusChangeListener listener) {
        ref.setOnFocusChangeListener(listener);
        return self();
    }

    public R x(float x) {
        ref.setX(x);
        return self();
    }

    public R y(float y) {
        ref.setY(y);
        return self();
    }

    public R z(float z) {
        ref.setZ(z);
        return self();
    }

    public R dx(float x) {
        ref.setTranslationX(x);
        return self();
    }

    public R dy(float y) {
        ref.setTranslationY(y);
        return self();
    }

    public R dz(float z) {
        ref.setTranslationZ(z);
        return self();
    }

    public R elevation(float elevation) {
        ref.setElevation(elevation);
        return self();
    }

    public R elevationDp(float elevation) {
        return elevation(dp2px(elevation));
    }

    public R width(int width) {
        ViewGroup.LayoutParams params = getLayoutParams();
        params.width = width;
        ref.setLayoutParams(params);
        return self();
    }

    public R widthDp(int width) {
        return width(dp2px(width));
    }

    public R height(int height) {
        ViewGroup.LayoutParams params = getLayoutParams();
        params.height = height;
        ref.setLayoutParams(params);
        return self();
    }

    public R heightDp(int height) {
        return height(dp2px(height));
    }

    public R size(int width, int height) {
        ViewGroup.LayoutParams params = getLayoutParams();
        params.width = width;
        params.height = height;
        ref.setLayoutParams(params);
        return self();
    }

    public R size(int size) {
        return size(size, size);
    }

    public R sizeDp(int width, int height) {
        return size(dp2px(width), dp2px(height));
    }

    public R sizeDp(int size) {
        return sizeDp(size, size);
    }

    public R minWidth(int width) {
        ref.setMinimumWidth(width);
        return self();
    }

    public R minWidthDp(int width) {
        return minWidth(dp2px(width));
    }

    public R minHeight(int height) {
        ref.setMinimumHeight(height);
        return self();
    }

    public R minHeightDp(int height) {
        return minHeight(dp2px(height));
    }

    public R margin(int left, int top, int right, int bottom) {
        ViewGroup.LayoutParams params = getLayoutParams();
        if (params instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) params).setMargins(left, top, right, bottom);
            ref.setLayoutParams(params);
        }
        return self();
    }

    public R margin(int margins) {
        return margin(margins, margins, margins, margins);
    }

    public R marginDp(int left, int top, int right, int bottom) {
        return margin(dp2px(left), dp2px(top), dp2px(right), dp2px(bottom));
    }

    public R marginDp(int margins) {
        return marginDp(margins, margins, margins, margins);
    }

    public R marginLeft(int margin) {
        ViewGroup.LayoutParams params = getLayoutParams();
        if (params instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) params).leftMargin = margin;
            ref.setLayoutParams(params);
        }
        return self();
    }

    public R marginLeftDp(int margin) {
        return marginLeft(dp2px(margin));
    }

    public R marginTop(int margin) {
        ViewGroup.LayoutParams params = getLayoutParams();
        if (params instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) params).topMargin = margin;
            ref.setLayoutParams(params);
        }
        return self();
    }

    public R marginTopDp(int margin) {
        return marginTop(dp2px(margin));
    }

    public R marginRight(int margin) {
        ViewGroup.LayoutParams params = getLayoutParams();
        if (params instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) params).rightMargin = margin;
            ref.setLayoutParams(params);
        }
        return self();
    }

    public R marginRightDp(int margin) {
        return marginRight(dp2px(margin));
    }

    public R marginBottom(int margin) {
        ViewGroup.LayoutParams params = getLayoutParams();
        if (params instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) params).bottomMargin = margin;
            ref.setLayoutParams(params);
        }
        return self();
    }

    public R marginBottomDp(int margin) {
        return marginBottom(dp2px(margin));
    }

    public R marginHorizontal(int margin) {
        return margin(margin, 0, margin, 0);
    }

    public R marginHorizontalDp(int margin) {
        return marginHorizontal(dp2px(margin));
    }

    public R marginVertical(int margin) {
        return margin(0, margin, 0, margin);
    }

    public R marginVerticalDp(int margin) {
        return marginVertical(dp2px(margin));
    }

    public R marginStart(int margin) {
        ViewGroup.LayoutParams params = getLayoutParams();
        if (params instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) params).setMarginStart(margin);
            ref.setLayoutParams(params);
        }
        return self();
    }

    public R marginStartDp(int margin) {
        return marginStart(dp2px(margin));
    }

    public R marginEnd(int margin) {
        ViewGroup.LayoutParams params = getLayoutParams();
        if (params instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) params).setMarginEnd(margin);
            ref.setLayoutParams(params);
        }
        return self();
    }

    public R marginEndDp(int margin) {
        return marginEnd(dp2px(margin));
    }

    public R padding(int left, int top, int right, int bottom) {
        ref.setPadding(left, top, right, bottom);
        return self();
    }

    public R padding(int padding) {
        return padding(padding, padding, padding, padding);
    }

    public R paddingDp(int left, int top, int right, int bottom) {
        return padding(dp2px(left), dp2px(top), dp2px(right), dp2px(bottom));
    }

    public R paddingDp(int padding) {
        return paddingDp(padding, padding, padding, padding);
    }

    public R paddingLeft(int padding) {
        ref.setPadding(padding, ref.getPaddingTop(), ref.getPaddingRight(), ref.getPaddingBottom());
        return self();
    }

    public R paddingLeftDp(int padding) {
        return paddingLeft(dp2px(padding));
    }

    public R paddingTop(int padding) {
        ref.setPadding(ref.getPaddingLeft(), padding, ref.getPaddingRight(), ref.getPaddingBottom());
        return self();
    }

    public R paddingTopDp(int padding) {
        return paddingTop(dp2px(padding));
    }

    public R paddingRight(int padding) {
        ref.setPadding(ref.getPaddingLeft(), ref.getPaddingTop(), padding, ref.getPaddingBottom());
        return self();
    }

    public R paddingRightDp(int padding) {
        return paddingRight(dp2px(padding));
    }

    public R paddingBottom(int padding) {
        ref.setPadding(ref.getPaddingLeft(), ref.getPaddingTop(), ref.getPaddingRight(), padding);
        return self();
    }

    public R paddingBottomDp(int padding) {
        return paddingBottom(dp2px(padding));
    }

    public R paddingHorizontal(int padding) {
        return padding(padding, ref.getPaddingTop(), padding, ref.getPaddingBottom());
    }

    public R paddingHorizontalDp(int padding) {
        return paddingHorizontal(dp2px(padding));
    }

    public R paddingVertical(int padding) {
        return padding(ref.getPaddingLeft(), padding, ref.getPaddingRight(), padding);
    }

    public R paddingVerticalDp(int padding) {
        return paddingVertical(dp2px(padding));
    }

    public R paddingStart(int padding) {
        ref.setPaddingRelative(padding, ref.getPaddingTop(), ref.getPaddingEnd(), ref.getPaddingBottom());
        return self();
    }

    public R paddingStartDp(int padding) {
        return paddingStart(dp2px(padding));
    }

    public R paddingEnd(int padding) {
        ref.setPaddingRelative(ref.getPaddingStart(), ref.getPaddingTop(), padding, ref.getPaddingBottom());
        return self();
    }

    public R paddingEndDp(int padding) {
        return paddingEnd(dp2px(padding));
    }

    @Override
    public Context getHuiContext() {
        return ref.getContext();
    }

    public R self() {
    	return (R) this;
    }

    public int dp2px(float dp) {
    	return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, getHuiContext().getResources().getDisplayMetrics());
    }

    private ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams params = ref.getLayoutParams();
        if (params == null) {
            params = new ViewGroup.MarginLayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            ref.setLayoutParams(params);
        }
        return params;
    }

    private Drawable getDrawable(int id) {
        Resources res = getHuiContext().getResources();
        String type = res.getResourceTypeName(id);
        if ("attr".equals(type)) {
            try (TypedArray t = getHuiContext().obtainStyledAttributes(new int[]{id})) {
                return t.getDrawable(0);
            }
        }
        return ContextCompat.getDrawable(getHuiContext(), id);
    }

}
