package com.example.bestbrofinderlogin;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class Profile extends AppCompatActivity {

    TextInputEditText editFirstName, editLastName, editLocation, editAge, editSchedule, editGender, editBio;
    ProgressBar progressBar;
    Button button;
    FirebaseUser user;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editFirstName = findViewById(R.id.userFirstName);
        editLastName = findViewById(R.id.userLastName);
        editLocation = findViewById(R.id.userLocation);
        editAge = findViewById(R.id.userAge);
        editSchedule = findViewById(R.id.userSchedule);
        editGender = findViewById(R.id.userGender);
        editBio = findViewById(R.id.userBio);
        progressBar = findViewById(R.id.progressBarProfile);
        button = findViewById(R.id.btn_submitProfile);
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
        user = auth.getCurrentUser();

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progressBar.setVisibility(View.VISIBLE);
                String firstName, lastName, location, schedule, gender, bio;
                int age;
                firstName = String.valueOf(editFirstName.getText());
                lastName = String.valueOf(editLastName.getText());
                location = String.valueOf(editLocation.getText());
                schedule = String.valueOf(editSchedule.getText());
                gender = String.valueOf(editGender.getText());
                bio = String.valueOf(editBio.getText());;
                try {
                    age = Integer.parseInt(String.valueOf(editAge.getText()));
                } catch (NumberFormatException e) {
                    Toast.makeText(Profile.this, "Enter a valid age", Toast.LENGTH_SHORT).show();
                    return;
                }

                if(TextUtils.isEmpty(firstName)){
                    Toast.makeText(Profile.this, "Enter First Name", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(lastName)){
                    Toast.makeText(Profile.this, "Enter Last Name", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(location)){
                    Toast.makeText(Profile.this, "Enter Location", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(schedule)){
                    Toast.makeText(Profile.this, "Enter Schedule", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(gender)){
                    Toast.makeText(Profile.this, "Enter Gender", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(bio)){
                    Toast.makeText(Profile.this, "Enter Bio", Toast.LENGTH_SHORT).show();
                    return;
                }
                UserInformation userInfo = new UserInformation(firstName,lastName, location, schedule, gender, bio, age);
                db.collection("userProfileInformation").document(user.getUid()).set(userInfo).addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void aVoid) {
                                Toast.makeText(Profile.this, "Data success", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(Profile.this, "Data failure", Toast.LENGTH_SHORT).show();
                            }
                        });
                progressBar.setVisibility(View.GONE);

            }
        });

    }
}