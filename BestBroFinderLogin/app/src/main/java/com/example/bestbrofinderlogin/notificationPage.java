package com.example.bestbrofinderlogin;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.auth.User;

import java.util.ArrayList;
import java.util.List;

public class notificationPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notificationpage);

        FirebaseFirestore db = FirebaseFirestore.getInstance();
        FirebaseAuth auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();

        RecyclerView recyclerView = findViewById(R.id.recyclerview);

        List<userDataNotificationPage> userDataNotificationPages = new ArrayList<userDataNotificationPage>();

        DocumentReference docRef = db.collection("userProfileInformation").document(user.getUid());
        docRef.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                if(documentSnapshot.exists()) {
                    UserInformation userInfo = documentSnapshot.toObject(UserInformation.class);
                    if(!userInfo.getCurrentMatches().isEmpty()){
                        for(int i = 0; i < userInfo.getCurrentMatches().size(); i++){
                            String matchUUID = userInfo.getCurrentMatches().get(i);
                            Log.d("UUID MSG", matchUUID);
                            DocumentReference docMatches = db.collection("userProfileInformation").document(matchUUID);
                            docMatches.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                                @Override
                                public void onSuccess(DocumentSnapshot documentSnapshot) {
                                    UserInformation userMatch = documentSnapshot.toObject(UserInformation.class);
                                    userDataNotificationPage userMatchDisplay = new userDataNotificationPage(userMatch.getPhoneNumber(), userMatch.getFirstName());
                                    userDataNotificationPages.add(userMatchDisplay);
                                }

                            });
                        }
                    }

                }
                else{
                    Log.d("User Info", "User information doesn't exist in database");
                }

            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new MyAdapter(getApplicationContext(), userDataNotificationPages));
    }
}