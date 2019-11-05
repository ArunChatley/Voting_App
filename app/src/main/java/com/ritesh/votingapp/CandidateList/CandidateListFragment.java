package com.ritesh.votingapp.CandidateList;


import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.ritesh.votingapp.AppConstants.AppConstant;
import com.ritesh.votingapp.AppConstants.Config;
import com.ritesh.votingapp.AppConstants.NetworkKey;
import com.ritesh.votingapp.R;
import com.ritesh.votingapp.Utilities.CommonUtility;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * A simple {@link Fragment} subclass.
 */
public class CandidateListFragment extends Fragment {
    @BindView(R.id.rv_candidateList)
    RecyclerView rvCandidateList;
    @BindView(R.id.pullToRefresh)
    SwipeRefreshLayout pullToRefresh;
    private Context context;
    private View view;
    private String stHdsID, candidate_Id, hd_society_id, hd_society_name, name, father_name, logo;
    private ProgressDialog dialog;
    private List<CandidateModel> candidateList = new ArrayList<>();


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.context = context;
    }

    public CandidateListFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_candidate_list, container, false);
        ButterKnife.bind(this, view);
        dialog = CommonUtility.custom_loader(context);

        Bundle bundle = getArguments();
        stHdsID = bundle.getString(NetworkKey.id);
        getCandidateList();

        pullToRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getCandidateList();
                pullToRefresh.setRefreshing(false);

            }
        });




        return view;
    }

 /*for getting the all candidate list which are eligible for elections*/
    private void getCandidateList() {
        dialog.show();
        candidateList.clear();
        AndroidNetworking.post(Config.GET_CANDIDATE)
                .addHeaders(NetworkKey.content_Type, NetworkKey.form_url_encoded)
                .addBodyParameter(NetworkKey.hds_id, stHdsID)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        if (response.optString(NetworkKey.response_code).equals(String.valueOf(200))) {

                            Log.d(AppConstant.candidate_response, response + "");


                            JSONArray condidateArray = response.optJSONArray(NetworkKey.condidate_list);

                            for (int i = 0; i < condidateArray.length(); i++) {

                                candidate_Id = condidateArray.optJSONObject(i).optString(NetworkKey.candidate_Id);
                                hd_society_id = condidateArray.optJSONObject(i).optString(NetworkKey.hd_society_id);
                                hd_society_name = condidateArray.optJSONObject(i).optString(NetworkKey.hd_society_name);
                                name = condidateArray.optJSONObject(i).optString(NetworkKey.name);
                                father_name = condidateArray.optJSONObject(i).optString(NetworkKey.father_name);
                                logo = condidateArray.optJSONObject(i).optString(NetworkKey.logo);

                                candidateList.add(new CandidateModel(candidate_Id,
                                        hd_society_id, hd_society_name, name, father_name, logo, stHdsID));
                            }

                            rvCandidateList.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false));
                            CandidateAdapter candidateAdapter = new CandidateAdapter(candidateList, context);
                            rvCandidateList.setAdapter(candidateAdapter);
                            dialog.dismiss();

                        }
                        if (response.optString(NetworkKey.response_code).equals(String.valueOf(0))) {

                            Toast.makeText(context, response.optString(NetworkKey.message), Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                        }

                    }

                    @Override
                    public void onError(ANError anError) {

                        Toast.makeText(context, AppConstant.something_wrong, Toast.LENGTH_SHORT).show();

                        Log.d(AppConstant.candidate_error, anError.getErrorBody() + "");
                        dialog.dismiss();

                    }
                });
    }


}
