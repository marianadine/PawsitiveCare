package com.example.pawsitivecare;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link PetInfoFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class PetInfoFragment extends Fragment {

    Activity activity;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public PetInfoFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment PetInfoFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static PetInfoFragment newInstance(String param1, String param2) {
        PetInfoFragment fragment = new PetInfoFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        activity = getActivity();
        //return inflater.inflate(R.layout.fragment_pet_info, container, false);

        View view = inflater.inflate(R.layout.fragment_pet_info, container, false);

        Button fb = view.findViewById(R.id.fb);
        fb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openfacebook();
            }
        });

        Button ig = view.findViewById(R.id.ig);
        ig.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openinstagram();
            }
        });

        Button gmail = view.findViewById(R.id.gmail);
        gmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                opengmail();
            }
        });

        Button twt = view.findViewById(R.id.twt);
        twt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                opentwitter();
            }
        });

        return view;

    }

    public void onStart() {
        super.onStart();
        Button toeatbtn = (Button) activity.findViewById(R.id.toeatbtn);
        toeatbtn.setOnClickListener(view -> {
            Intent intent = new Intent (activity, FoodsToEatPage.class);
            startActivity(intent);
        });

        Button toavoidbtn = (Button) activity.findViewById(R.id.toavoidbtn);
        toavoidbtn.setOnClickListener(view -> {
            Intent intent = new Intent(activity, FoodstoAvoidPage.class);
            startActivity(intent);
        });

        Button groombtn = (Button) activity.findViewById(R.id.groombtn);
        groombtn.setOnClickListener(view -> {
            Intent intent = new Intent(activity, GroomingPage.class);
            startActivity(intent);
        });

        Button disbtn = (Button) activity.findViewById(R.id.disbtn);
        disbtn.setOnClickListener(view -> {
            Intent intent = new Intent(activity, BasicDiseasesPage.class);
            startActivity(intent);
        });

        Button aidbtn = (Button) activity.findViewById(R.id.aidbtn);
        aidbtn.setOnClickListener(view -> {
            Intent intent = new Intent(activity, FirstAidPage.class);
            startActivity(intent);
        });

        Button vaccbtn = (Button) activity.findViewById(R.id.vaccbtn);
        vaccbtn.setOnClickListener(view -> {
            Intent intent = new Intent(activity, VaccinePage.class);
            startActivity(intent);
        });

        Button kaponbtn = (Button) activity.findViewById(R.id.kaponbtn);
        kaponbtn.setOnClickListener(view -> {
            Intent intent = new Intent(activity, SpayingAndNeuteringPage.class);
            startActivity(intent);
        });
    }

    private void openfacebook() {
        // Create an Intent to view a website
        Intent facebookIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/groups/765242865490695/"));
        startActivity(facebookIntent);
    }

    private void openinstagram() {
        // Create an Intent to view a website
        Intent instagramIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/pawsitivecare_ph?igsh=MXFwM2plY2xsZzlxdQ=="));
        startActivity(instagramIntent);
    }

    private void opengmail() {
        // Create an Intent to view a website
        Intent gmailIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://mail.google.com/"));
        startActivity(gmailIntent);
    }

    private void opentwitter() {
        // Create an Intent to view a website
        Intent twitterIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://twitter.com/?lang=en"));
        startActivity(twitterIntent);
    }
}