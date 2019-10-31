package com.ritesh.votingapp.Utilities;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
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


    public static AlertDialog successAlert(Context context){



        AlertDialog alertDialog = new AlertDialog.Builder(context)
                .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                       dialog.dismiss();

                    }
                })
                /*.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                })*/
                .create();
//        alertDialog.setTitle("Alert");
        alertDialog.setMessage("Voting Process Successfully");

        /*alertDialog.setButton(AlertDialog.BUTTON_NEUTRAL, "OK",
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });*/


        return alertDialog;

    }



}
