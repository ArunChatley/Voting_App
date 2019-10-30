package com.ritesh.votingapp.CandidateList;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.ritesh.votingapp.AppConstants.AppConstant;
import com.ritesh.votingapp.R;
import com.ritesh.votingapp.Voting.VotingFragment;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.util.List;
import butterknife.BindView;
import butterknife.ButterKnife;
import de.hdodenhof.circleimageview.CircleImageView;

public class CandidateAdapter extends RecyclerView.Adapter<CandidateAdapter.ViewHolder> {

    private List<CandidateModel> candidateList;
    private Context context;
    private LayoutInflater inflater;
    private View view;

    public CandidateAdapter() {
    }

    public CandidateAdapter(List<CandidateModel> candidateList, Context context) {
        this.candidateList = candidateList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        view = inflater.inflate(R.layout.candidate_view, null, false);
        ViewHolder cViewHolder = new ViewHolder(view);

        return cViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {


        holder.txtCandidateName.setText(candidateList.get(position).getCandidateName());
        holder.txtFatherName.setText(candidateList.get(position).getFather_name());
        holder.txtSocietyCandidate.setText(candidateList.get(position).getSocietyName());
        Picasso.with(context).load(candidateList.get(position).getLogo()).into(holder.imageCandidate);


         holder.candidate_layout.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {


                /* File logofile = new File(candidateList.get(position).getLogo());

                 int absoluteFile = Integer.parseInt(logofile.getAbsolutePath());*/
                 VotingFragment votingFragment = new VotingFragment();
                 Bundle bundle = new Bundle();
                 bundle.putString(AppConstant.candidate_id,candidateList.get(position).getCondidateId());
                 bundle.putString(AppConstant.candidate_father_name,candidateList.get(position).getFather_name());
                 bundle.putString(AppConstant.candidate_name,candidateList.get(position).getCandidateName());
                 bundle.putString(AppConstant.image_logo,candidateList.get(position).getLogo());
                 bundle.putString(AppConstant.HdsState,candidateList.get(position).getHdsState());
                 votingFragment.setArguments(bundle);
                 ((AppCompatActivity)context).getSupportFragmentManager().beginTransaction().replace(R.id.main_container,votingFragment).addToBackStack(null).commit();
             }
         });



    }

    @Override
    public int getItemCount() {
        return candidateList.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.image_candidate)
        CircleImageView imageCandidate;
        @BindView(R.id.txt_candidateName)
        TextView txtCandidateName;
        @BindView(R.id.txt_father_name)
        TextView txtFatherName;
        @BindView(R.id.txt_society_candidate)
        TextView txtSocietyCandidate;
        @BindView(R.id.candidate_layout)
        LinearLayout candidate_layout;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this,itemView);
        }
    }
}
