package com.ritesh.votingapp.CandidateList;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.ritesh.votingapp.AppConstants.Config;
import com.ritesh.votingapp.AppConstants.NetworkKey;
import com.ritesh.votingapp.R;

import org.json.JSONArray;
import org.json.JSONObject;

public class VotingFragment extends Fragment {
    TextView candidate_name,father_name,textView;
    ImageView logo;
    Button cancel;
    Bundle bundle=getArguments();
    private Context context;
    public VotingFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_voting, container, false);




        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        /*String id =bundle.getString("key1");
        String candidate_name =bundle.getString("key1");
        String father_name =bundle.getString("key1");
        String image_logo =bundle.getString("key1");
        textView=view.findViewById(R.id.tv1);
        candidate_name.setText(s2);
        father_name.setText(s2);
        image_logo.setText(s2);*/

//        private void voting() {
//            AndroidNetworking.post(Config.POST_VOTE)
//                    .addHeaders(NetworkKey.content_Type,NetworkKey.form_url_encoded)
//                    .addBodyParameter(NetworkKey.hd,stHdsID)
//                    .build()
//                    .getAsJSONObject(new JSONObjectRequestListener() {
//                        @Override
//                        public void onResponse(JSONObject response) {
//
//                            if (response.optString(NetworkKey.response_code).equals(String.valueOf(200))) {
//
//                                Log.d("Candidate response", response + "");
//
//
//                                JSONArray condidateArray= response.optJSONArray(NetworkKey.condidate_list);
//
//
//
//
//                            }
//                            if (response.optString(NetworkKey.response_code).equals(String.valueOf(0))) {
//
//                               Toast.makeText(context, response.optString(NetworkKey.message), Toast.LENGTH_SHORT).show();
//                            }
//
//                        }
//
//                        @Override
//                        public void onError(ANError anError) {
//
//                            Toast.makeText(context, "Something Went Wrong, Try After Some Time", Toast.LENGTH_SHORT).show();
//                            Log.d("Candidate Error",anError.getErrorBody()+"");
//
//                        }
//                    });
//        }

    }
}
