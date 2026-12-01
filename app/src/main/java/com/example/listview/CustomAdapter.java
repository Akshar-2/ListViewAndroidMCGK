package com.example.listview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

public class CustomAdapter extends BaseAdapter {
    Context context;
    String[] title = {"Item 1","Item 2","Item 3","Item 4","Item 5","Item 6"};
    String[] subtitle = {"Sub Item 1","Sub Item 2","Sub Item 3","Sub Item 4","Sub Item 5","Sub Item 6"};

    public CustomAdapter(Context context) {
        this.context = context;
    }

    @Override
    public int getCount() { return title.length; }
    @Override
    public Object getItem(int position) { return title[position]; }
    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.list_row, null);

        TextView tvTitle = view.findViewById(R.id.tvTitle);
        TextView tvSubtitle = view.findViewById(R.id.tvSubtitle);

        tvTitle.setText(title[position]);
        tvSubtitle.setText(subtitle[position]);

        return view;
    }
}
