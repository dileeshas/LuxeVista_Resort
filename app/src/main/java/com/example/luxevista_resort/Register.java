package com.example.luxevista_resort;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Register extends AppCompatActivity {

    DBHelper dbh;
    EditText n,un,pw,cpw;
    Button button1, button2, button3;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        dbh=new DBHelper(this);

        n=(EditText) findViewById(R.id.name);
        un=(EditText) findViewById(R.id.uname);
        pw=(EditText) findViewById(R.id.pssword);
        cpw=(EditText) findViewById(R.id.confirmpassword);


        button1=(Button) findViewById(R.id.register);
        button2=(Button) findViewById(R.id.reset);
        button3=(Button) findViewById(R.id.signup);

//button codes

        //Back button
        ImageButton backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> Register.this.onBackPressed());

        //register button code
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = n.getText().toString();
                String username = un.getText().toString();
                String password = pw.getText().toString();
                String confirmPassword = cpw.getText().toString();

                if (name.isEmpty() || username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                    Toast.makeText(Register.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!password.equals(confirmPassword)) {
                    Toast.makeText(Register.this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
                    return;
                }

                long r = dbh.insertRegisteredUser(name, username, password);

                if (r != -1) {
                    Toast.makeText(Register.this, "Successfully Registered!", Toast.LENGTH_SHORT).show();
                    n.setText("");
                    un.setText("");
                    pw.setText("");
                    cpw.setText("");
                } else {
                    Toast.makeText(Register.this, "Unsuccessful, Try again!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        //reset button code
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                n.setText("");
                un.setText("");
                pw.setText("");
                cpw.setText("");
            }
        });

        //Signup button code
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Register.this, Login.class);
                startActivity(intent);
                Toast.makeText(Register.this, "Go to Sign In page", Toast.LENGTH_SHORT).show();
            }
        });

    }
}