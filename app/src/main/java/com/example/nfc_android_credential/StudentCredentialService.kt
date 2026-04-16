package com.example.nfc_android_credential

import android.nfc.cardemulation.HostApduService
import android.os.Bundle
import android.util.Log

class StudentCredentialService : HostApduService() {

    override fun processCommandApdu(commandApdu: ByteArray?, extras: Bundle?): ByteArray {
        if (commandApdu == null) return Constants.STATUS_FAILED

        val hexCommand = commandApdu.toHex()
        Log.d("HCE", "Received APDU: $hexCommand")

        return when {
            isSelectAid(commandApdu) -> {
                Log.d("HCE", "Select AID matched")
                Constants.STATUS_SUCCESS
            }
            isGetData(commandApdu) -> {
                Log.d("HCE", "Get Data requested, sending token")
                val tokenBytes = Constants.CREDENTIAL_TOKEN.toByteArray(Charsets.UTF_8)
                tokenBytes + Constants.STATUS_SUCCESS
            }
            else -> {
                Log.d("HCE", "Unknown command")
                Constants.STATUS_UNKNOWN_COMMAND
            }
        }
    }

    override fun onDeactivated(reason: Int) {
        Log.d("HCE", "Deactivated: $reason")
    }

    private fun isSelectAid(commandApdu: ByteArray): Boolean {
        return commandApdu.size >= Constants.SELECT_AID_COMMAND.size &&
                commandApdu.sliceArray(0 until Constants.SELECT_AID_COMMAND.size)
                    .contentEquals(Constants.SELECT_AID_COMMAND)
    }

    private fun isGetData(commandApdu: ByteArray): Boolean {
        return commandApdu.size >= Constants.GET_DATA_COMMAND.size &&
                commandApdu.sliceArray(0 until Constants.GET_DATA_COMMAND.size)
                    .contentEquals(Constants.GET_DATA_COMMAND)
    }

    private fun ByteArray.toHex(): String = joinToString("") { "%02X".format(it) }
}
