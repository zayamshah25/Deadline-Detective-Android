package com.deadlinedetective.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Reusable component 2: empty-state message (Assignments, Planner). */
public class EmptyStateView extends LinearLayout {

    public EmptyStateView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setOrientation(VERTICAL);
        setGravity(Gravity.CENTER);
        int pad = (int) (24 * getResources().getDisplayMetrics().density);
        setPadding(pad, pad, pad, pad);
        LayoutInflater.from(context).inflate(R.layout.view_empty_state, this, true);
        TypedArray t = context.obtainStyledAttributes(attrs, R.styleable.EmptyStateView);
        ((TextView) findViewById(R.id.empty_title)).setText(t.getString(R.styleable.EmptyStateView_emptyTitle));
        ((TextView) findViewById(R.id.empty_message)).setText(t.getString(R.styleable.EmptyStateView_emptyMessage));
        t.recycle();
    }
}
