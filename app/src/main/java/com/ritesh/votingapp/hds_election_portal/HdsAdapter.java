package com.ritesh.votingapp.hds_election_portal;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.ritesh.votingapp.AppConstants.NetworkKey;
import com.ritesh.votingapp.AppConstants.ShredPref;
import com.ritesh.votingapp.CandidateList.CandidateListFragment;
import com.ritesh.votingapp.R;
import com.squareup.picasso.Picasso;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import de.hdodenhof.circleimageview.CircleImageView;

public class HdsAdapter extends RecyclerView.Adapter<HdsAdapter.ViewHolder> {


    private List<HdsModel> myList;
    private Context context;
    private LayoutInflater inflater;
    private View view;

    public HdsAdapter() {
    }

    public HdsAdapter(List<HdsModel> myList, Context context) {
        this.myList = myList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        view = inflater.inflate(R.layout.socitey_view, null, false);
        ViewHolder viewHolder = new ViewHolder(view);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        holder.txtSociteyName.setText(myList.get(position).getStSociteyName());
        holder.txtSociteySector.setText(myList.get(position).getSttStSociteyAddress());
        holder.txtDescription.setText(myList.get(position).getStDescription());
        Picasso.with(context).load(myList.get(position).getImageSocitey()).into(holder.imgView);




        holder.societyView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                ShredPref.savedSharedHds(context ,"hds", myList.get(position).getStSociteyID());
                CandidateListFragment candidateListFragment = new CandidateListFragment();
                Bundle bundle = new Bundle();
                bundle.putString(NetworkKey.id, myList.get(position).getStSociteyID());
                candidateListFragment.setArguments(bundle);
       ((AppCompatActivity)context).getSupportFragmentManager().beginTransaction().replace(R.id.main_container,candidateListFragment).addToBackStack(null).commit();
            }
        });


    }

    @Override
    public int getItemCount() {
        return myList.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        @BindView(R.id.imgView)
        CircleImageView imgView;
        @BindView(R.id.txt_socitey_name)
        TextView txtSociteyName;
        @BindView(R.id.txt_socitey_sector)
        TextView txtSociteySector;
        @BindView(R.id.txt_description)
        TextView txtDescription;
        @BindView(R.id.society_view)
        LinearLayout societyView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);


        }
    }
}
