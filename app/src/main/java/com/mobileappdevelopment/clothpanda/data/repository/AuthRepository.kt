package com.mobileappdevelopment.clothpanda.data.repository

import com.mobileappdevelopment.clothpanda.data.model.UserProfile
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

class AuthRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val db: DatabaseReference = FirebaseDatabase.getInstance().getReference("users")
) {
    suspend fun signUp(email: String, password: String, name: String): Result<UserProfile> {
        return try {
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            val firebaseUser = authResult.user ?: throw Exception("User is null after signUp")

            // send verification email (best practice)
            firebaseUser.sendEmailVerification().await()

            // Save user profile to Realtime DB
            val profile = UserProfile(uid = firebaseUser.uid, name = name, email = email)
            db.child(firebaseUser.uid).setValue(profile).await()

            // Optionally sign out here if you want user to verify before continuing:
            auth.signOut()

            Result.success(profile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signIn(email: String, password: String): Result<Unit> {
        return try {
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val user = authResult.user ?: throw Exception("User not found after sign in")

            // Check verification — if you want to allow unverified login, remove this block.
            if (!user.isEmailVerified) {
                // sign out so no half-signed-in state remains
                auth.signOut()
                return Result.failure(Exception("Email not verified. Please verify your email (check inbox)."))
            }

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun resetPassword(email: String): Result<Unit> {
        return try {
            auth.sendPasswordResetEmail(email).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun signOut() = auth.signOut()
    fun currentUser() = auth.currentUser
}
