package com.deadlinedetective.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;

import com.google.android.material.card.MaterialCardView;

/** Reusable component 1: number + label card (Dashboard, Planner, Analytics). */
public class StatCardView extends MaterialCardView {

    private final TextView valueView;

    public StatCardView(Context context, AttributeSet attrs) {
        super(context, attrs);
        LayoutInflater.from(context).inflate(R.layout.view_stat_card, this, true);
        valueView = findViewById(R.id.stat_value);
        TextView labelView = findViewById(R.id.stat_label);
        TypedArray t = context.obtainStyledAttributes(attrs, R.styleable.StatCardView);
        labelView.setText(t.getString(R.styleable.StatCardView_statLabel));
        String value = t.getString(R.styleable.StatCardView_statValue);
        valueView.setText(value == null ? "0" : value);
        t.recycle();
    }

    public void setValue(String value) {
        valueView.setText(value);
    }
}
