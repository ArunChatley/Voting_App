package com.ritesh.votingapp.hds_election_portal;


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
import com.androidnetworking.common.Priority;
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
public class ElectionFragment extends Fragment {

    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.pullToRefresh)
    SwipeRefreshLayout pullToRefresh;
    private View view;
    private Context context;
    List<HdsModel> sociteyList = new ArrayList<>();
    String id, name, description, address, image;
    private ProgressDialog dialog;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.context = context;
    }

    public ElectionFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_election, container, false);
        ButterKnife.bind(this, view);


        dialog = CommonUtility.custom_loader(context);
        getSocitey();

        pullToRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getSocitey();
                pullToRefresh.setRefreshing(false);

            }
        });



        return view;
    }
/*get the socitey list in the which election occurs*/
    private void getSocitey() {
        dialog.show();
        sociteyList.clear();
        AndroidNetworking.get(Config.GET_SOCITY)
                .setPriority(Priority.HIGH)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        if (response.optString(NetworkKey.response_code).equals(String.valueOf(200))) {

                            JSONArray socityArray = response.optJSONArray(NetworkKey.housing_development_socity);
                            Log.i(AppConstant.election_response, response + "");

                            for (int i = 0; i < socityArray.length(); i++) {

                                id = socityArray.optJSONObject(i).optString(NetworkKey.id);
                                name = socityArray.optJSONObject(i).optString(NetworkKey.name);
                                address = socityArray.optJSONObject(i).optString(NetworkKey.address);
                                description = socityArray.optJSONObject(i).optString(NetworkKey.description);
                                image = socityArray.optJSONObject(i).optString(NetworkKey.image);

                                sociteyList.add(new HdsModel(id, name, address, description, image));

                            }

                            recyclerView.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false));
                            HdsAdapter hdsAdapter = new HdsAdapter(sociteyList, context);
                            recyclerView.setAdapter(hdsAdapter);

                            dialog.dismiss();

                        }
                        dialog.dismiss();


                    }

                    @Override
                    public void onError(ANError anError) {

                        Log.i(AppConstant.election_error, anError.getErrorBody() + "");

                        dialog.dismiss();
                        Toast.makeText(context, AppConstant.something_wrong, Toast.LENGTH_SHORT).show();

                    }
                });

    }

}
