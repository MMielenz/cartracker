package com.mmielenz.cartracker.feature_authentication

import androidx.lifecycle.ViewModel
import java.security.MessageDigest
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
import android.util.Base64

class AuthenticationViewModel : ViewModel() {
    fun pbkdf2(password: String, salt: ByteArray,
               iterations: Int = 100_000, keyLen: Int = 256): ByteArray {
        val spec = PBEKeySpec(password.toCharArray(), salt, iterations, keyLen)
        val skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
        return skf.generateSecret(spec).encoded
    }

    // SHA256-Hashfunktion
    fun sha256(input: ByteArray): ByteArray {
        return MessageDigest.getInstance("SHA-256").digest(input)
    }

    // Challenge-Response-Verifikation
    fun verifyPassword(
        passwordInput: String,
        saltBase64: String,
        nonce: String,
        proofBase64: String
    ): Boolean {
        val salt = Base64.decode(saltBase64, Base64.NO_WRAP)
        val verifier = pbkdf2(passwordInput, salt)
        val nonceBytes = nonce.toByteArray(Charsets.UTF_8)
        val combined = verifier + nonceBytes
        val localProof = sha256(combined)
        val proof = Base64.decode(proofBase64, Base64.NO_WRAP)
        return localProof.contentEquals(proof)
    }
}