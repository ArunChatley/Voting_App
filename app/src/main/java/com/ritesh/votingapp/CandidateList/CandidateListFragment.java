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

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.ritesh.votingapp.AppConstants.AppConstant;
import com.ritesh.votingapp.AppConstants.Config;
import com.ritesh.votingapp.AppConstants.NetworkKey;
import com.ritesh.votingapp.AppConstants.ShredPref;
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
    private Context context;
    private View view;
    private String stHdsID,candidate_Id,hd_society_id,hd_society_name,name,father_name,logo,hdsState;
    private ProgressDialog dialog;
    private List<CandidateModel> candidateList=new ArrayList<>();
    private String title;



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
        ButterKnife.bind(this,view);
        dialog = CommonUtility.custom_loader(context);

        Bundle bundle=getArguments();

        if (bundle!=null){

            stHdsID=bundle.getString(NetworkKey.id);
            getCandidateList();


        }
        else {

            hdsState=ShredPref.readSharedHds(context ,"hds", null);
            fetchCandidateList();

        }







        /*if (savedInstanceState==null){



        }else if (savedInstanceState==null || stHdsID==null){

            stHdsID=savedInstanceState.getString("sthdsId");
            getCandidateList();
        }*/


        /*Bundle bundle=getArguments();
        stHdsID=bundle.getString(NetworkKey.id);



        if (stHdsID==null){

            hdsState= bundle.getString(AppConstant.HdsState);

            fetchCandidateList();

        }else {
            getCandidateList();
        }*/


        return view;
    }

    private void fetchCandidateList() {

        dialog.show();
        candidateList.clear();
        AndroidNetworking.post(Config.GET_CANDIDATE)
                .addHeaders(NetworkKey.content_Type,NetworkKey.form_url_encoded)
                .addBodyParameter(NetworkKey.hds_id,hdsState)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        if (response.optString(NetworkKey.response_code).equals(String.valueOf(200))) {

                            Log.d("fetch response", response + "");


                            JSONArray condidateArray= response.optJSONArray(NetworkKey.condidate_list);

                            for (int i=0;i<condidateArray.length();i++){

                                candidate_Id= condidateArray.optJSONObject(i).optString(NetworkKey.candidate_Id);
                                hd_society_id= condidateArray.optJSONObject(i).optString(NetworkKey.hd_society_id);
                                hd_society_name= condidateArray.optJSONObject(i).optString(NetworkKey.hd_society_name);
                                name=condidateArray.optJSONObject(i).optString(NetworkKey.name);
                                father_name=condidateArray.optJSONObject(i).optString(NetworkKey.father_name);
                                logo=condidateArray.optJSONObject(i).optString(NetworkKey.logo);

                                candidateList.add(new CandidateModel(candidate_Id,
                                        hd_society_id,hd_society_name,name,father_name,logo,stHdsID));
                            }

                            rvCandidateList.setLayoutManager(new LinearLayoutManager(context,LinearLayoutManager.VERTICAL,false));
                            CandidateAdapter candidateAdapter=new CandidateAdapter(candidateList,context);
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

                        Toast.makeText(context, "Something Went Wrong, Try After Some Time", Toast.LENGTH_SHORT).show();

                        Log.d("fetch Error",anError.getErrorBody()+"");
                        dialog.dismiss();

                    }
                });
    }


    private void getCandidateList() {
        dialog.show();
        candidateList.clear();
        AndroidNetworking.post(Config.GET_CANDIDATE)
                .addHeaders(NetworkKey.content_Type,NetworkKey.form_url_encoded)
                .addBodyParameter(NetworkKey.hds_id,stHdsID)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        if (response.optString(NetworkKey.response_code).equals(String.valueOf(200))) {

                            Log.d("Candidate response", response + "");


                           JSONArray condidateArray= response.optJSONArray(NetworkKey.condidate_list);

                           for (int i=0;i<condidateArray.length();i++){

                              candidate_Id= condidateArray.optJSONObject(i).optString(NetworkKey.candidate_Id);
                              hd_society_id= condidateArray.optJSONObject(i).optString(NetworkKey.hd_society_id);
                              hd_society_name= condidateArray.optJSONObject(i).optString(NetworkKey.hd_society_name);
                              name=condidateArray.optJSONObject(i).optString(NetworkKey.name);
                              father_name=condidateArray.optJSONObject(i).optString(NetworkKey.father_name);
                              logo=condidateArray.optJSONObject(i).optString(NetworkKey.logo);

                              candidateList.add(new CandidateModel(candidate_Id,
                                      hd_society_id,hd_society_name,name,father_name,logo,stHdsID));
                            }

                           rvCandidateList.setLayoutManager(new LinearLayoutManager(context,LinearLayoutManager.VERTICAL,false));
                           CandidateAdapter candidateAdapter=new CandidateAdapter(candidateList,context);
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

                        Toast.makeText(context, "Something Went Wrong, Try After Some Time", Toast.LENGTH_SHORT).show();

                        Log.d("Candidate Error",anError.getErrorBody()+"");
                        dialog.dismiss();

                    }
                });
    }



    /*@Override
    public void onSaveInstanceState(Bundle savedInstanceState) {
        super.onSaveInstanceState(savedInstanceState);

        savedInstanceState.putString("sthdsId", stHdsID);

    }*/


    /*@Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        if (savedInstanceState != null) {
            //Restore the fragment's state here


        }
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        //Save the fragment's state here
        getFragmentManager().beginTransaction().replace(R.id.main_container, new CandidateListFragment()).commit();
    }*/



}
