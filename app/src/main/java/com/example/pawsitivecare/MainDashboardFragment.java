package com.example.pawsitivecare;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MainDashboardFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MainDashboardFragment extends Fragment {

    Activity activity2;


    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public MainDashboardFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment MainDashboardFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static MainDashboardFragment newInstance(String param1, String param2) {
        MainDashboardFragment fragment = new MainDashboardFragment();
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
        activity2 = getActivity();
        //return inflater.inflate(R.layout.fragment_main_dashboard, container, false);

        View view = inflater.inflate(R.layout.fragment_main_dashboard, container, false);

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
        Button learnbtn = (Button) activity2.findViewById(R.id.learnbtn);
        learnbtn.setOnClickListener(view -> {
            Fragment petinfofrag = new PetInfoFragment();
            FragmentTransaction fn = getActivity().getSupportFragmentManager().beginTransaction().setReorderingAllowed(true).addToBackStack(null);
            fn.replace(R.id.fragment_container, petinfofrag).commit();
        });

        Button osbtn = (Button) activity2.findViewById(R.id.osbtn);
        osbtn.setOnClickListener(view -> {
            Fragment osfrag = new OurStoryFragment();
            FragmentTransaction fn = getActivity().getSupportFragmentManager().beginTransaction().setReorderingAllowed(true).addToBackStack(null);
            fn.replace(R.id.fragment_container, osfrag).commit();
        });

        Button bookbtnproceed = (Button) activity2.findViewById(R.id.bookbtnproceed);
        bookbtnproceed.setOnClickListener(view -> {
            Fragment bookfrag = new BookingFragment();
            FragmentTransaction fn = getActivity().getSupportFragmentManager().beginTransaction().setReorderingAllowed(true).addToBackStack(null);
            fn.replace(R.id.fragment_container, bookfrag).commit();
        });

        Button rubtn = (Button) activity2.findViewById(R.id.rubtn);

        rubtn.setOnClickListener(view -> {
            RateUs rateusdialog = new RateUs(requireContext());
            rateusdialog.getWindow().setBackgroundDrawable(new ColorDrawable(getResources().getColor(android.R.color.transparent)));
            rateusdialog.setCancelable(false);
            rateusdialog.show();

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