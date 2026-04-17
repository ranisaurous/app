package com.example.app.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.app.models.User
import com.example.app.navigation.ROUTE_DASHBOARD
import com.example.app.navigation.ROUTE_LOGIN
import com.example.app.navigation.ROUTE_REGISTER
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthWebException
import com.google.firebase.database.FirebaseDatabase

class AuthViewModel(var navController: NavHostController,var context: Context){
    var mAuth= FirebaseAuth.getInstance()

    //register function
//    fun signup(fullname: String, email: String, password: String, confirmpass: String){
//        if (email.isBlank()|| password.isBlank()|| confirmpass.isBlank()) {
//            Toast.makeText(context, "email and password can't be the same", Toast.LENGTH_LONG)
//                .show()
//            return
//        }
//            else if(password!=confirmpass) {
//            Toast.makeText(context, "password do not match", Toast.LENGTH_LONG).show()
//            return
//        }
//            else{
//                mAuth.createUserWithEmailAndPassword(email,password)
//                    .addOnCompleteListener{
//                        if(it.isSuccessful){
//                            var userdata= User(fullname, email, password, userId = mAuth.currentUser!!.uid)
//                            var regRef= FirebaseDatabase.getInstance().getReference()
//                                .child("Users/"+mAuth.currentUser!!.uid)
//                            regRef.setValue(userdata).addOnCompleteListener{
//                                if (it.isSuccessful){
//                                    Toast.makeText(context,"Registration successful", Toast.LENGTH_LONG).show()
//                                    navController.navigate(ROUTE_LOGIN)
//                                }
//                                else{
//                                    Toast.makeText(context,"Registration failed"+{it.exception!!.message}, Toast.LENGTH_LONG).show()
//                                    navController.navigate(ROUTE_REGISTER)
//                                }
//
//                            }
//                        }
//                        else{
//                            navController.navigate(ROUTE_REGISTER)
//                        }
//                }
//        }
//    }





    //register function
    fun signup(fullname: String, email: String, password: String, confirmpass: String) {
        //validation
        if (email.isBlank() || password.isBlank() || confirmpass.isBlank()) {
            Toast.makeText(context, "Email and password cannot be  blank", Toast.LENGTH_LONG).show()
            return
        } else if (password != confirmpass) {
            Toast.makeText(context, "password do not match", Toast.LENGTH_LONG).show()
        } else {
            mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener {
                    if (it.isSuccessful) {
                        val userdata = User(fullname, email, password, mAuth.currentUser!!.uid)
                        //realtime db
                        val regRef = FirebaseDatabase.getInstance().getReference()
                            .child("Users/" + mAuth.currentUser!!.uid)
                        regRef.setValue(userdata).addOnCompleteListener {
                            if (it.isSuccessful) {
                                Toast.makeText(
                                    context,
                                    "user registered succeffuly",
                                    Toast.LENGTH_LONG
                                ).show()
                                navController.navigate(ROUTE_LOGIN)
                            } else {
                                Toast.makeText(
                                    context,
                                    "${it.exception!!.message}",
                                    Toast.LENGTH_LONG
                                ).show()
                                navController.navigate(ROUTE_REGISTER)
                            }
                        }
                    } else {
                        navController.navigate(ROUTE_REGISTER)
                    }
                }
        }
    }
    // login function
    fun login(email: String, password: String){
        mAuth.signInWithEmailAndPassword(email,password)
            .addOnCompleteListener {
                if(it.isSuccessful){
                    Toast.makeText(context,"Login Successful", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_DASHBOARD)
                }
                else{
                    Toast.makeText(context,"Error logging in",Toast.LENGTH_LONG).show()
                }
            }
    }
    // sign out function
    fun signout(){
        mAuth.signOut()
        navController.navigate(ROUTE_LOGIN)
        {popUpTo(0)}
    }
    //get user profile
    fun getCurrentUserName(onResult: (String) -> Unit) {
        val userId = mAuth.currentUser?.uid

        if (userId != null) {
            val ref = FirebaseDatabase.getInstance()
                .getReference("Users/$userId")

            ref.get().addOnSuccessListener { snapshot ->
                val name = snapshot.child("fullname").value.toString()
                onResult(name)
            }.addOnFailureListener {
                onResult("User")
            }
        } else {
            onResult("User")
        }
    }

}

