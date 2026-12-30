package com.nitrogen.magnet.customviews;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;

import com.nitrogen.magnet.R;

public class MagnetTitleButton extends RelativeLayout {

    public MagnetTitleButton(@NonNull Context context) {
        super(context);
        init(context);
    }
    String txtTitle;
    int titleColor,textSize,iconStart,iconEnd;
    Drawable icStart;
    public MagnetTitleButton(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        TypedArray ta = context.obtainStyledAttributes(attrs , R.styleable.TitleButton , 0 , 0);
        txtTitle = ta.getString(R.styleable.TitleButton_title_text);
        titleColor = ta.getColor(R.styleable.TitleButton_title_textColor, getResources().getColor(R.color.text_title));
        textSize = (int) ta.getDimension(R.styleable.TitleButton_title_textSize,14);
//        iconStart = ta.getInteger(R.styleable.TitleButton_start_icon,0);
//        icStart = ta.getDrawable(R.styleable.TitleButton_start_icon);
//        txtTitleSize = ta.getDimension(R.styleable.TitleButton_title_textSize, 18);
        ta.recycle();
        init(context);
    }
    View root;
    AppCompatTextView textView;
    private void init(Context context) {
        root = inflate(context, R.layout.magnet_button_title ,this);
        textView = root.findViewById(R.id.text);
        textView.setText(txtTitle);
        textView.setTextColor(titleColor);
        textView.setTextSize(textSize);
//        textView.setCompoundDrawables(null,null,icStart,null);
    }

}
