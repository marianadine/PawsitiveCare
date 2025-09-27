package com.example.pawsitivecare;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.annotation.NonNull;

public class RateUs extends Dialog {
    float userrating = 0;

    public RateUs(@NonNull Context context) {
        super(context);
        setContentView(R.layout.activity_rating_page);

        Button later = findViewById(R.id.later);
        Button submit = findViewById(R.id.submit);
        RatingBar ratingBar = findViewById(R.id.ratingBar);
        ImageView image = findViewById(R.id.ratingimage);

        int [] images = {R.drawable.onestar, R.drawable.twostar,R.drawable.threestar,
                R.drawable.fourstar, R.drawable.fivestar};

        later.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });


        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
                if (rating <= 1) {
                    image.setImageResource(images[0]);
                } else if (rating <= 2) {
                    image.setImageResource(images[1]);
                } else if (rating <= 3) {
                    image.setImageResource(images[2]);
                } else if (rating <= 4) {
                    image.setImageResource(images[3]);
                } else if (rating <= 5) {
                    image.setImageResource(images[4]);
                }

                animateImage(image);

                userrating = rating;

                submit.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (userrating == 1) {
                            Toast toast = Toast.makeText(getContext(),
                                    "We're sorry to hear that you're unsatisfied. Please let us know how we can improve.",
                                    Toast.LENGTH_SHORT);
                            toast.show();

                            dismiss();
                        } else if (userrating == 2) {
                            Toast toast = Toast.makeText(getContext(),
                                    "Thank you for your feedback. We're constantly working to enhance our services.",
                                    Toast.LENGTH_SHORT);
                            toast.show();

                            dismiss();
                        } else if (userrating == 3) {
                            Toast toast = Toast.makeText(getContext(),
                                    "We appreciate your feedback. We're working to make our services the best.",
                                    Toast.LENGTH_SHORT);
                            toast.show();

                            dismiss();
                        } else if (userrating == 4) {
                            Toast toast = Toast.makeText(getContext(),
                                    "Thank you for your positive feedback! We're glad you had a good experience.",
                                    Toast.LENGTH_SHORT);
                            toast.show();

                            dismiss();
                        } else if (userrating == 5) {
                            Toast toast = Toast.makeText(getContext(),
                                    "Wow! Thank you for the excellent rating! We're thrilled to have met your expectations.",
                                    Toast.LENGTH_SHORT);
                            toast.show();

                            dismiss();
                        } else if (userrating == 0){
                            Toast toast = Toast.makeText(getContext(),
                                    "Please select a rating from 1 to 5 stars. ",
                                    Toast.LENGTH_SHORT);
                            toast.show();
                        }
                    }
                });
            }
        });
    }

    private void animateImage(ImageView ratingImage) {
        ScaleAnimation animate = new ScaleAnimation(0, 1f, 0, 1f,
                Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        animate.setFillAfter(true);
        animate.setDuration(200);
        ratingImage.startAnimation(animate);
    }
}
