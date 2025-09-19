package org.bklvsc.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.AdapterView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import org.bklvsc.myapplication.databinding.ContragentBinding;

import java.util.ArrayList;
import java.util.List;
import static android.widget.AdapterView.OnItemClickListener;

/*
The adapter is what fills the Recycler view. It's main responsibilities are:
    - To create the view holders
    - Bind data to it
    - Tell the RecyclerView how many items to expect

*/
/*
One of the best features of the recycler view is that it asks the adapter to create enough instances of view holder to fit
in the screen. Once the a view is scrolled out (meaning it's not visible) the recycle view puts that instance inside a recycled pool.
When the next item comes into the screen, the recycler will use an available instance inside the pool and will call the onBindViewHolder
to bind the new data. This mechanism allows a smooth loading even when we could need to load hundreds or thousands of views.
What dictates whether new view holders should be created or re-binded to new data is the LayoutManager. T

 */
public class GetContragentsAdapter extends RecyclerView.Adapter<GetContragentsAdapter.ContragentViewHolder> {
    List<ContragentInfo> contragents = new ArrayList<>();
    private OnItemActionListener listener;

    public GetContragentsAdapter(OnItemActionListener listener){
        this.listener = listener;
    }

    public void setContragents(List<ContragentInfo> contragents) {
        this.contragents = contragents;
        notifyDataSetChanged();
    }

    static class ContragentViewHolder extends RecyclerView.ViewHolder{
        ContragentBinding binding;
        public ContragentViewHolder(@NonNull ContragentBinding binding, OnItemActionListener listener) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bindInfo(ContragentInfo info, OnItemActionListener listener){
            binding.getRoot().setOnClickListener(v -> {
                if(listener != null) listener.onItemClick(info);
            });
            binding.nameContragent.setText(info.getName());
            binding.telContragent.setText(info.getPhone());
        }
    }

    @NonNull
    @Override
    //Called by the recycle view to create view holders
    public ContragentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Layout Inflater - used to convert a layout XML file into a View object in memory.
        //ContragentBinding is the generated ViewBinding class for contragent.xml layout.
        ContragentBinding binding = ContragentBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ContragentViewHolder(binding, listener);
    }

    @Override
    //Called by the recycle view to tell the adapter "bind the data at this position to this holder"
    public void onBindViewHolder(@NonNull ContragentViewHolder holder, int position) {
        holder.bindInfo(contragents.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return contragents.size();
    }

    public interface OnItemActionListener {
        void onItemClick(ContragentInfo info);
    }
}
