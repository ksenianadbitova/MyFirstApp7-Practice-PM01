package com.example.myfirstapp;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

public class CustomArrayAdapter extends ArrayAdapter<Task> {

    private List<Task> tasks;
    private float fontSize;

    public CustomArrayAdapter(Context context, List<Task> tasks, float fontSize) {
        super(context, android.R.layout.simple_list_item_1, tasks);
        this.tasks = tasks;
        this.fontSize = fontSize;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(android.R.layout.simple_list_item_1, parent, false);
        }

        Task task = tasks.get(position);
        TextView textView = convertView.findViewById(android.R.id.text1);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextSize(fontSize);
        textView.setText("#" + task.getId() + " " + task.getTitle());

        return convertView;
    }
}