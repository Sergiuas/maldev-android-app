package com.example.proiectandroid2025.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.example.proiectandroid2025.holders.QuestionHolder;
import com.example.proiectandroid2025.models.Question;
import com.example.proiectandroid2025.R;


import java.util.ArrayList;
import java.util.List;
public class QuestionListAdapter extends BaseAdapter {
    private final List<Question> items;
    private final LayoutInflater inflater;
    private final List<String> selectedAnswers;
    private boolean showResults = false;
    private Integer defaultTextColor = null;

    public QuestionListAdapter(Context context, List<Question> items) {
        this.items = items;
        this.inflater = LayoutInflater.from(context);
        this.selectedAnswers = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            selectedAnswers.add("");
        }
    }

    public void setShowResults(boolean show) {
        this.showResults = show;
        notifyDataSetChanged();
    }

    @Override public int getCount()           { return items.size(); }
    @Override public Question getItem(int i)  { return items.get(i); }
    @Override public long getItemId(int i)    { return items.get(i).getId(); }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        QuestionHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.question_layout, parent, false);
            holder = new QuestionHolder();
            holder.textViewQuestion = convertView.findViewById(R.id.textViewQuestion);
            holder.radioGroupOptions = convertView.findViewById(R.id.radioGroupOptions);
            holder.radioButtonOption1 = convertView.findViewById(R.id.radioButtonOption1);
            holder.radioButtonOption2 =convertView.findViewById(R.id.radioButtonOption2);
            holder.radioButtonOption3 =convertView.findViewById(R.id.radioButtonOption3);
            convertView.setTag(holder);
            defaultTextColor = holder.radioButtonOption1.getCurrentTextColor();
        } else {
            holder = (QuestionHolder) convertView.getTag();
        }

        Question q = getItem(position);
        String prev = selectedAnswers.get(position);

        holder.textViewQuestion.setText(q.getQuestion_text());
        holder.radioButtonOption1.setText(q.getOption1());
        holder.radioButtonOption2.setText(q.getOption2());
        holder.radioButtonOption3.setText(q.getOption3());

        int resetColor = defaultTextColor != null ? defaultTextColor : Color.BLACK;
        holder.radioButtonOption1.setTextColor(resetColor);
        holder.radioButtonOption2.setTextColor(resetColor);
        holder.radioButtonOption3.setTextColor(resetColor);

        holder.radioButtonOption1.setEnabled(!showResults);
        holder.radioButtonOption2.setEnabled(!showResults);
        holder.radioButtonOption3.setEnabled(!showResults);

        holder.radioGroupOptions.setOnCheckedChangeListener(null);
        holder.radioGroupOptions.clearCheck();
        if (prev.equals(q.getOption1())) holder.radioButtonOption1.setChecked(true);
        else if (prev.equals(q.getOption2())) holder.radioButtonOption2.setChecked(true);
        else if (prev.equals(q.getOption3())) holder.radioButtonOption3.setChecked(true);

        if (showResults) {
            String sol = q.getSolution();
            if (q.getOption1().equals(sol)) holder.radioButtonOption1.setTextColor(Color.GREEN);
            if (q.getOption2().equals(sol)) holder.radioButtonOption2.setTextColor(Color.GREEN);
            if (q.getOption3().equals(sol)) holder.radioButtonOption3.setTextColor(Color.GREEN);
            if (!prev.isEmpty() && !prev.equals(sol)) {
                if (holder.radioButtonOption1.isChecked()) holder.radioButtonOption1.setTextColor(Color.RED);
                if (holder.radioButtonOption2.isChecked()) holder.radioButtonOption2.setTextColor(Color.RED);
                if (holder.radioButtonOption3.isChecked()) holder.radioButtonOption3.setTextColor(Color.RED);
            }
        } else {
            holder.radioGroupOptions.setOnCheckedChangeListener((group, checkedId) -> {
                String sel = "";
                if (checkedId == holder.radioButtonOption1.getId()) sel = q.getOption1();
                else if (checkedId == holder.radioButtonOption2.getId()) sel = q.getOption2();
                else if (checkedId == holder.radioButtonOption3.getId()) sel = q.getOption3();
                selectedAnswers.set(position, sel);
            });
        }

        return convertView;
    }

    public int computeScore() {
        int score = 0;
        for (int i = 0; i < items.size(); i++) {
            if (selectedAnswers.get(i).equals(items.get(i).getSolution())) score++;
        }
        return score;
    }
}