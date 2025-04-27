package com.example.proiectandroid2025.adapters;

import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.example.proiectandroid2025.R;
import com.example.proiectandroid2025.holders.TestHolder;
import com.example.proiectandroid2025.models.Module;
import com.example.proiectandroid2025.models.Test;

import java.util.List;

public class TestListAdapter extends BaseAdapter {
    private final List<Test> items;
    private final LayoutInflater inflater;

    public TestListAdapter(Context context, List<Test> items) {
        this.items = items;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Test getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return getItem(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        TestHolder holder;

        if (convertView ==null) {
            convertView = inflater.inflate(R.layout.item_quiz, parent, false);
            holder = new TestHolder();
            holder.imageViewQuizCircle = convertView.findViewById(R.id.imageViewQuizCircle);
            holder.textViewQuizTitle = convertView.findViewById(R.id.textViewQuizTitle);
            holder.textViewQuizScore = convertView.findViewById(R.id.textViewQuizScore);
            convertView.setTag(holder);
        } else {
            holder = (TestHolder) convertView.getTag();
        }

        Test test = getItem(position);
        holder.textViewQuizTitle.setText(test.getTitle());
        holder.textViewQuizScore.setText(Integer.toString(test.getScore()) + "/" + Integer.toString(test.getNumber_of_questions()));

        int score = test.getScore();
        if (score > 3) {
            holder.imageViewQuizCircle.setImageResource(R.drawable.green_circle);
        } else if (score > 2) {
            holder.imageViewQuizCircle.setImageResource(R.drawable.orange_circle);
        } else if (score >= 1) {
            holder.imageViewQuizCircle.setImageResource(R.drawable.red_circle);
        } else {
            holder.imageViewQuizCircle.setImageResource(R.drawable.gray_circle);
        }

        return convertView;
    }
}
