
package com.example.splashactivity;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class CourseAdapter extends ArrayAdapter<String> {

    public CourseAdapter(Context context, List<String> courses) {
        super(context, android.R.layout.simple_list_item_1, courses);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        TextView courseName;

        if (convertView == null) {
            courseName = new TextView(getContext());
        } else {
            courseName = (TextView) convertView;
        }

        courseName.setText(getItem(position));
        courseName.setTextSize(18);
        courseName.setTextColor(Color.BLACK);
        courseName.setTypeface(null, Typeface.BOLD);
        courseName.setPadding(25, 30, 25, 30);
        courseName.setBackgroundColor(Color.WHITE);

        return courseName;
    }
}
