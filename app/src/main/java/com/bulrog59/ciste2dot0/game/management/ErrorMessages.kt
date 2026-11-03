package com.bulrog59.ciste2dot0.game.management

import com.bulrog59.ciste2dot0.R
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.storage.StorageException
import java.io.IOException

object ErrorMessages {

    // Explanation shown to the player: the raw Firebase text ("An unknown error occurred...") means nothing to them.
    fun reasonFor(ex: Exception): Int =
        when (ex) {
            is StorageException -> storageReason(ex)
            is FirebaseFirestoreException -> firestoreReason(ex)
            is FirebaseNetworkException, is IOException -> R.string.error_network
            else -> R.string.error_try_later
        }

    private fun storageReason(ex: StorageException): Int =
        when {
            ex.httpResultCode == 402 || ex.httpResultCode == 403 -> R.string.error_sharing_unavailable
            ex.errorCode == StorageException.ERROR_NOT_AUTHORIZED ||
                    ex.errorCode == StorageException.ERROR_NOT_AUTHENTICATED ||
                    ex.errorCode == StorageException.ERROR_QUOTA_EXCEEDED -> R.string.error_sharing_unavailable
            ex.errorCode == StorageException.ERROR_OBJECT_NOT_FOUND -> R.string.error_game_not_on_server
            ex.errorCode == StorageException.ERROR_RETRY_LIMIT_EXCEEDED -> R.string.error_network
            else -> R.string.error_try_later
        }

    private fun firestoreReason(ex: FirebaseFirestoreException): Int =
        when (ex.code) {
            FirebaseFirestoreException.Code.PERMISSION_DENIED,
            FirebaseFirestoreException.Code.UNAUTHENTICATED -> R.string.error_sharing_unavailable
            FirebaseFirestoreException.Code.UNAVAILABLE,
            FirebaseFirestoreException.Code.DEADLINE_EXCEEDED -> R.string.error_network
            else -> R.string.error_try_later
        }
}
