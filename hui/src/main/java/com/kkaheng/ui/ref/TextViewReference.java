package com.kkaheng.ui.ref;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.TextView;

public class TextViewReference<T extends TextView, R extends TextViewReference<T, R>> extends ViewReference<T, R> {

    public TextViewReference(T view) {
        super(view);
    }

    public R gravity(int g) {
        ref.setGravity(g);
        return self();
    }

    public R text(CharSequence text) {
        ref.setText(text);
        return self();
    }

    public R hint(CharSequence hint) {
        ref.setHint(hint);
        return self();
    }

    public R textSize(float size) {
        ref.setTextSize(size);
        return self();
    }

    public R textSizeDp(float size) {
        ref.setTextSize(TypedValue.COMPLEX_UNIT_DIP, size);
        return self();
    }

    public R textSizePx(float size) {
        ref.setTextSize(TypedValue.COMPLEX_UNIT_PX, size);
        return self();
    }

    public R textColor(int color) {
        ref.setTextColor(color);
        return self();
    }

    public R textColor(ColorStateList colors) {
        ref.setTextColor(colors);
        return self();
    }

    public R hintColor(int color) {
        ref.setHintTextColor(color);
        return self();
    }

    public R hintColor(ColorStateList colors) {
        ref.setHintTextColor(colors);
        return self();
    }

    public R ellipsize(TextUtils.TruncateAt ellipsize) {
        ref.setEllipsize(ellipsize);
        return self();
    }

    public R singleLine(boolean singleLine) {
        ref.setSingleLine(singleLine);
        return self();
    }

    public R singleLine() {
        ref.setSingleLine();
        return self();
    }

    public R textIsSelectable(boolean selectable) {
        ref.setTextIsSelectable(selectable);
        return self();
    }

    public R textIsSelectable() {
        return textIsSelectable(true);
    }

    public R typeface(Typeface typeface) {
        ref.setTypeface(typeface);
        return self();
    }

    public R typeface(int style) {
        ref.setTypeface(ref.getTypeface(), style);
        return self();
    }

    public R lines(int lines) {
        ref.setLines(lines);
        return self();
    }

    public R minLines(int lines) {
        ref.setMinLines(lines);
        return self();
    }

    public R maxLines(int lines) {
        ref.setMaxLines(lines);
        return self();
    }

    public R ems(int ems) {
        ref.setEms(ems);
        return self();
    }

    public R minEms(int ems) {
        ref.setMinEms(ems);
        return self();
    }

    public R maxEms(int ems) {
        ref.setMaxEms(ems);
        return self();
    }

    public R maxWidth(int width) {
        ref.setMaxWidth(width);
        return self();
    }

    public R maxHeight(int height) {
        ref.setMaxHeight(height);
        return self();
    }

    public R maxWidthDp(int width) {
        return maxWidth(dp2px(width));
    }

    public R maxHeightDp(int height) {
        return maxHeight(dp2px(height));
    }

    public static <T extends TextView> TextViewReference<T, ?> of(T v) {
        return new TextViewReference<>(v);
    }

}
