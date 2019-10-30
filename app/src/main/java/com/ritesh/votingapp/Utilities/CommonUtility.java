package com.ritesh.votingapp.Utilities;

import android.app.ProgressDialog;
import android.content.Context;

import com.ritesh.votingapp.R;

public class CommonUtility {

    public static ProgressDialog custom_loader(Context context){

        final ProgressDialog dialog = new ProgressDialog(context, R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading");
        return dialog;
    }

}
