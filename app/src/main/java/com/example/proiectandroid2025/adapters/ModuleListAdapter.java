package com.example.proiectandroid2025.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.example.proiectandroid2025.R;
import com.example.proiectandroid2025.data.AppDatabase;
import com.example.proiectandroid2025.data.ModuleDao;
import com.example.proiectandroid2025.holders.ModuleHolder;
import com.example.proiectandroid2025.models.Module;

import java.util.List;
import java.util.concurrent.Executors;

public class ModuleListAdapter extends BaseAdapter {

    private final List<Module> items;
    private final LayoutInflater inflater;
    public ModuleListAdapter(Context context, List<Module> items) {
        this.items    = items;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Module getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return getItem(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ModuleHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_module, parent, false);
            holder = new ModuleHolder();
            holder.imageViewModuleCircle = convertView.findViewById(R.id.imageViewModuleCircle);
            holder.textViewModuleTitle   = convertView.findViewById(R.id.textViewModuleTitle);
            holder.checkBoxModuleLearned = convertView.findViewById(R.id.checkBoxModuleLearned);
            convertView.setTag(holder);
        } else {
            holder = (ModuleHolder) convertView.getTag();
        }

        Module module = getItem(position);
        holder.textViewModuleTitle.setText(module.getTitle());
        holder.checkBoxModuleLearned.setChecked(module.isLearned());

        String difficulty = module.getDifficulty();
        switch (difficulty) {
            case "easy":
                holder.imageViewModuleCircle.setImageResource(R.drawable.green_circle);
                break;
            case "medium":
                holder.imageViewModuleCircle.setImageResource(R.drawable.orange_circle);
                break;
            case "hard":
                holder.imageViewModuleCircle.setImageResource(R.drawable.red_circle);
                break;
            default:
                break;
        }

        holder.checkBoxModuleLearned.setOnCheckedChangeListener((cb, isChecked) -> {
            module.setLearned(isChecked);

            Executors.newSingleThreadExecutor().execute(() -> {
                ModuleDao dao = AppDatabase
                        .getDatabase(cb.getContext())
                        .moduleDao();
                dao.update(module);
            });
        });

        return convertView;
    }
}
