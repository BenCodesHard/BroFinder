package com.example.bestbrofinderlogin;
import static android.content.ContentValues.TAG;


import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    FirebaseAuth auth;
    Button buttonProfile;
    Button buttonLogout;
    Button buttonNotification;
    Button buttonYes;
    Button buttonNo;
    TextView userName;
    TextView userBio;
    FirebaseUser user;
    ArrayList<UserInformation> userInfoList;

    FirebaseUser[] otherUsers;
    int currentUserIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        auth = FirebaseAuth.getInstance();
        buttonProfile = findViewById(R.id.profileButton);
        buttonLogout = findViewById(R.id.logoutButton);
        buttonYes = findViewById(R.id.yesButton);
        buttonNo = findViewById(R.id.noButton);
        userName = findViewById(R.id.user_name);
        userBio = findViewById(R.id.user_details);
        buttonNotification = findViewById(R.id.notificationButton);
        userInfoList = new ArrayList<UserInformation>();
        user = auth.getCurrentUser();
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        // Start listing users from the beginning, 1000 at a time.]



        if(user==null){
            Intent intent = new Intent(getApplicationContext(), Login.class);
            startActivity(intent);
            finish();
        }

        db.collection("userProfileInformation")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {

                                Log.d(TAG, document.getId() + " => " + document.getData());
                                userInfoList.add(document.toObject(UserInformation.class));
                            }
                        } else {
                            Log.d(TAG, "Error getting documents: ", task.getException());
                        }
                        if(userInfoList.get(currentUserIndex)!=null){
                            UserInformation firstUser = userInfoList.get(currentUserIndex);
                            userName.setText(firstUser.getFirstLast());
                            userBio.setText(firstUser.getBioStuff());
                        }
                        else{
                            userName.setText("NO USERS EXIST?!");
                        }

                    }
                });


        buttonYes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentUserIndex++;
                
                nextUser();
            }
        });

        buttonNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentUserIndex++;
                nextUser();
            }
        });


        buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), Login.class);
                startActivity(intent);
                finish();
                FirebaseAuth.getInstance().signOut();
            }
        });


        // Method for switching to profile screen from login screen.
        buttonProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), Profile.class);
                startActivity(intent);
                finish();
            }
        });

        // Switching to notification screen
        buttonNotification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), notificationPage.class);
                startActivity(intent);
                finish();
            }
        });

    }
    void nextUser(){
        if(userInfoList.size()-1 < currentUserIndex){
            currentUserIndex = 0;
        }
        if(userInfoList.get(currentUserIndex)!=null){
            UserInformation firstUser = userInfoList.get(currentUserIndex);
            userName.setText(firstUser.getFirstLast());
            userBio.setText(firstUser.getBioStuff());
        }
        else{
            userName.setText("NO USERS EXIST?!");
        }
    }
}