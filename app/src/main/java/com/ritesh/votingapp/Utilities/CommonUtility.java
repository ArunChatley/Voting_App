package com.ritesh.votingapp.Utilities;

import android.app.ProgressDialog;
import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.ritesh.votingapp.AppConstants.Config;
import com.ritesh.votingapp.AppConstants.NetworkKey;
import com.ritesh.votingapp.CandidateList.CandidateAdapter;
import com.ritesh.votingapp.CandidateList.CandidateModel;
import com.ritesh.votingapp.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.List;

public class CommonUtility {

    public static ProgressDialog custom_loader(Context context){

        final ProgressDialog dialog = new ProgressDialog(context, R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading");
        return dialog;
    }



}
