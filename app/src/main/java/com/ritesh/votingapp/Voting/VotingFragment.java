package com.ritesh.votingapp.Voting;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.ritesh.votingapp.AppConstants.AppConstant;
import com.ritesh.votingapp.AppConstants.Config;
import com.ritesh.votingapp.AppConstants.NetworkKey;
import com.ritesh.votingapp.CandidateList.CandidateListFragment;
import com.ritesh.votingapp.CandidateList.CandidateModel;
import com.ritesh.votingapp.MainActivity;
import com.ritesh.votingapp.R;
import com.ritesh.votingapp.Utilities.CommonUtility;
import com.squareup.picasso.Picasso;

import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class VotingFragment extends Fragment {

    View view;
    @BindView(R.id.image_candidate)
    ImageView imageCandidate;
    @BindView(R.id.txt_candidateName)
    TextView txtCandidateName;
    @BindView(R.id.txt_fatherName)
    TextView txtFatherName;
    @BindView(R.id.btn_vote)
    Button btnVote;
    @BindView(R.id.btn_cancel)
    Button btnCancel;
    private Context context;
    private String candidate_Id, candidate_name, father_name;
    private List<CandidateModel> candidateList = new ArrayList<>();
    private String logo,HdsState;
    private ProgressDialog dialog;
    private AlertDialog alertDialog;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.context = context;
    }

    public VotingFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_voting, container, false);
        ButterKnife.bind(this, view);

        dialog = CommonUtility.custom_loader(context);
        alertDialog=CommonUtility.successAlert(context);

        Bundle bundle = getArguments();
        candidate_Id = bundle.getString(AppConstant.candidate_id);
        father_name = bundle.getString(AppConstant.candidate_father_name);
        candidate_name = bundle.getString(AppConstant.candidate_name);
        HdsState = bundle.getString(AppConstant.HdsState);
        txtFatherName.setText(father_name);
        txtCandidateName.setText(candidate_name);
        logo = bundle.getString(AppConstant.image_logo);
        Picasso.with(context).load(logo).into(imageCandidate);



        return view;
    }


    @OnClick({R.id.btn_vote, R.id.btn_cancel})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.btn_vote:
                postVote();

                break;
            case R.id.btn_cancel:
                getActivity().onBackPressed();
            break;
        }


    }

    private void postVote() {
        dialog.show();
        AndroidNetworking.post(Config.POST_VOTE)
                .addBodyParameter(NetworkKey.condidate_id, candidate_Id)
                .addBodyParameter(NetworkKey.counter, AppConstant.counter)
                .setPriority(Priority.HIGH)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        if (response.optString(NetworkKey.response_code).equals(AppConstant.responseCode)) {
                            Log.d("VoteResponse", response + "");

                            alertDialog.show();
                            btnVote.setEnabled(false);
                            btnCancel.setEnabled(false);
                            dialog.dismiss();

                           /* AlertDialog alertDialog = new AlertDialog.Builder(context)
                                    .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                                        @Override
                                        public void onClick(DialogInterface dialog, int which) {




                                        }
                                    }).create();
                            alertDialog.setMessage("Voting Process Successfully");
                            alertDialog.show();*/
                        }
                    }
                    @Override
                    public void onError(ANError anError) {

                        Log.d("VoteError", anError.getErrorBody() + "");
                        dialog.dismiss();

                    }
                });



        new CountDownTimer(6000, 1000) {
            public void onTick(long millisUntilFinished) {
                btnVote.setText("00:0" + millisUntilFinished / 1000);
                btnVote.setEnabled(false);
                btnCancel.setEnabled(false);
                btnVote.setBackgroundColor(getResources().getColor(R.color.md_grey_600));
                btnCancel.setBackgroundColor(getResources().getColor(R.color.md_grey_600));
            }
            public void onFinish() {
                btnVote.setEnabled(true);
                btnCancel.setEnabled(true);
                btnVote.setText(AppConstant.vote);
                btnVote.setBackgroundColor(getResources().getColor(R.color.md_green_A400));
                btnCancel.setBackgroundColor(getResources().getColor(R.color.md_red_A200));
            }
        }.start();

    }
}
