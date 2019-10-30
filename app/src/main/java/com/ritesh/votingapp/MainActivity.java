package com.ritesh.votingapp;

import android.os.Bundle;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.ritesh.votingapp.hds_election_portal.ElectionFragment;

import butterknife.BindView;
import butterknife.ButterKnife;

public class MainActivity extends AppCompatActivity {


    @BindView(R.id.main_container)
    FrameLayout mainContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ButterKnife.bind(this);
       getSupportFragmentManager().beginTransaction().add(R.id.main_container,new ElectionFragment()).commit();


    }

    @Override
    public void onBackPressed() {
        getSupportFragmentManager().beginTransaction().add(R.id.main_container,new ElectionFragment()).commit();

    }


    /*@Override
    public void onBackPressed() {
        if(getFragmentManager().getBackStackEntryCount() == 0) {
            super.onBackPressed();
        }
        else {
            getFragmentManager().popBackStack();
        }
    }*/


}
