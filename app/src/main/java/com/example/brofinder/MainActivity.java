package com.example.brofinder;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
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
import com.google.firebase.ktx.Firebase;

import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
    FirebaseAuth auth;
    Button buttonLogout, buttonSubmit;
    TextView textView;
    ProgressBar progressBar;

    TextInputEditText nameEdit, ageEdit;
    FirebaseUser user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        auth = FirebaseAuth.getInstance();
        buttonLogout = findViewById(R.id.logout_btn);
        textView = findViewById(R.id.user_details);
        user = auth.getCurrentUser();
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        progressBar = findViewById(R.id.progressBarData);
        buttonSubmit = findViewById(R.id.submit_btn);
        nameEdit = findViewById(R.id.nameEntry);
        ageEdit = findViewById(R.id.ageEntry);



        if(user == null){
            Intent intent = new Intent(getApplicationContext(), Login.class);
            startActivity(intent);
            finish();
        }
        else{
            textView.setText(user.getEmail());
        }
        buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                Intent intent = new Intent(getApplicationContext(), Login.class);
                startActivity(intent);
                finish();
            }
        });
        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progressBar.setVisibility(View.VISIBLE);
                String name = String.valueOf(nameEdit.getText());


                if(TextUtils.isEmpty(name)){
                    Toast.makeText(MainActivity.this, "Enter Name", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(TextUtils.isEmpty(ageEdit.getText())){
                    Toast.makeText(MainActivity.this, "Enter Age", Toast.LENGTH_SHORT).show();
                    return;
                }
                int age = Integer.parseInt(String.valueOf(ageEdit.getText()));


                HashMap<String, Object> userData = new HashMap<>();
                userData.put("Name", name);
                userData.put("Age", age);


                db.collection("userData").document(user.getUid()).set(userData).addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void aVoid) {
                                Toast.makeText(MainActivity.this, "Data success", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(MainActivity.this, "Data failure", Toast.LENGTH_SHORT).show();
                            }
                        });
                progressBar.setVisibility(View.GONE);
            }
        });




    }
}