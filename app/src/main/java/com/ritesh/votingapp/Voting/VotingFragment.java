package com.ritesh.votingapp.Voting;

import android.app.ProgressDialog;
import android.content.Context;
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

        Bundle bundle = getArguments();
        candidate_Id = bundle.getString(AppConstant.candidate_id);
        father_name = bundle.getString(AppConstant.candidate_father_name);
        candidate_name = bundle.getString(AppConstant.candidate_name);
        HdsState = bundle.getString(AppConstant.HdsState);

        txtFatherName.setText(father_name);
        txtCandidateName.setText(candidate_name);


       /* AndroidNetworking.get(Config.GET_PARTICULAR_CANDIDATE)
                .addQueryParameter(NetworkKey.condidate_id,candidate_Id)
                .setPriority(Priority.HIGH)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        Log.d("LogoResponse",response+"");
                        Picasso.with(context).load("https://election.appzilla.in/public/uploads/80787838.png").into(imageCandidate);

                    }

                    @Override
                    public void onError(ANError anError) {

                        Log.d("LogoError",anError.getErrorBody()+"");

                    }
                });*/

        logo = bundle.getString(AppConstant.image_logo);
        Picasso.with(context).load(logo).into(imageCandidate);


////        imageCandidate.setImageResource(logo);
//        Bitmap bitmap = BitmapFactory.decodeFile(String.valueOf(new File(String.valueOf(logo))));
//        imageCandidate.setImageBitmap(bitmap);


        return view;
    }


    @OnClick({R.id.btn_vote, R.id.btn_cancel})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.btn_vote:
                postVote();

                break;
            case R.id.btn_cancel:
               CandidateListFragment candidateListFragment=new CandidateListFragment();
//                 Bundle bundle = new Bundle();
//                bundle.putString(AppConstant.HdsState,HdsState);
//                candidateListFragment.setArguments(bundle);



               /* FragmentManager fm = getFragmentManager();
                fm.addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() {
                    @Override
                    public void onBackStackChanged() {
                        if(getFragmentManager().getBackStackEntryCount() == 0)
                            ((AppCompatActivity)context).finish();
                    }
                });*/


                getFragmentManager().beginTransaction().replace(R.id.main_container, candidateListFragment).addToBackStack(null).commit();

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
                            Toast.makeText(context, response.optString(NetworkKey.message), Toast.LENGTH_SHORT).show();
//                            Toast.makeText(context, "Next Voter try after 5 seconds", Toast.LENGTH_SHORT).show();

                            btnVote.setEnabled(false);
                            dialog.dismiss();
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
//                textViewTimer.setText("seconds remaining for OTP : " + millisUntilFinished / 1000);


                btnVote.setText("00:" + millisUntilFinished / 1000);

                btnVote.setEnabled(false);
            }

            public void onFinish() {
                btnVote.setEnabled(true);
                btnVote.setText(AppConstant.vote);
            }
        }.start();




        /*new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                btnVote.setEnabled(true);

            }
        }, 5000);*/

        /*final Timer timer=new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {


            }
        },0,5000);

    }*/

    /*public void setImage(Integer bmp){
        imageCandidate.setImageResource(bmp);
    }*/

    }



}
