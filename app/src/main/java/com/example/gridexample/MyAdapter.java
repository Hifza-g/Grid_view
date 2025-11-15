package com.example.gridexample;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class MyAdapter extends BaseAdapter {

    private final Context context;
    private final int[] images;
    private final String[] names;
    private final LayoutInflater inflater;

    public MyAdapter(Context context, int[] images, String[] names) {
        this.context = context;
        this.images = images;
        this.names = names;
        // It's more efficient to get the inflater once in the constructor.
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return names.length; // It's safer to use the length of the text array
    }

    @Override
    public Object getItem(int position) {
        return null; // Not used in this example
    }

    @Override
    public long getItemId(int position) {
        return 0; // Not used in this example
    }

    /**
     * This is the core method that creates and populates each grid cell.
     */
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        // The 'convertView' is a recycled view. If it's null, we need to create a new one.
        if (convertView == null) {
            // Inflate our custom layout for the grid item.
            convertView = inflater.inflate(R.layout.dummygridview, parent, false);

            // Create a new ViewHolder to hold the views.
            holder = new ViewHolder();
            holder.imageView = convertView.findViewById(R.id.imageView);
            holder.textView = convertView.findViewById(R.id.textView);

            // Store the holder with the view using a tag.
            convertView.setTag(holder);
        } else {
            // If convertView is not null, it's a recycled view. We can just retrieve the holder.
            holder = (ViewHolder) convertView.getTag();
        }

        // Now, populate the views in the holder with the correct data for the position.
        holder.imageView.setImageResource(images[position]);
        holder.textView.setText(names[position]);

        return convertView;
    }

    /**
     * A static inner class to hold references to the views for a single grid item.
     * This avoids repeated calls to findViewById(), making scrolling much smoother.
     */
    private static class ViewHolder {
        ImageView imageView;
        TextView textView;
    }
}
