package com.example.nfc_android_credential

object Constants {
    const val AID = "F0010203040506"
    
    // Student Info
    const val STUDENT_NAME = "Example student"
    const val ZID = "z9999991"
    const val FACULTY = "Engineering"
    const val PROGRAM = "Computer Science"
    const val CREDENTIAL_ID = "fe42a94d-df62-41cc-8e93-5d3059f404c7"
    const val STATUS = "ACTIVE"

    // Hardcoded raw token (JWT)
    const val CREDENTIAL_TOKEN = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdHVkZW50TnVtYmVyIjoiejk5OTk5OTEiLCJ6SWQiOiJ6OTk5OTk5MSIsImZhY3VsdHkiOiJFbmdpbmVlcmluZyIsInByb2dyYW0iOiJDb21wdXRlciBTY2llbmNlIiwiaXNzdWVEYXRlIjoiMjAyNi0wNC0xNlQwODo1Njo1NC40Mjg0NDIrMDA6MDAiLCJleHBpcnlEYXRlIjoiMjAyNy0wNC0xNlQwODo1Njo1NC40Mjg0NDIrMDA6MDAiLCJjcmVkZW50aWFsSWQiOiJmZTQyYTk0ZC1kZjYyLTQxY2MtOGU5My01ZDMwNTlmNDA0YzciLCJpYXQiOjE3NzYzMjk4MTQsImV4cCI6MTgwNzg2NTgxNH0.cK0sBOm8S5U6P2P0o_C0M5RAGj5mQ3DVNdCIJ9_VSYo"

    // APDU Commands
    // SELECT AID: 00 A4 04 00 [Len] [AID]
    val SELECT_AID_COMMAND = byteArrayOf(
        0x00.toByte(), // CLA (Class)
        0xA4.toByte(), // INS (Instruction)
        0x04.toByte(), // P1 (Parameter 1)
        0x00.toByte()  // P2 (Parameter 2)
    )

    // GET DATA: 00 CA 00 00
    val GET_DATA_COMMAND = byteArrayOf(
        0x00.toByte(), // CLA
        0xCA.toByte(), // INS
        0x00.toByte(), // P1
        0x00.toByte()  // P2
    )

    // Status Words
    val STATUS_SUCCESS = byteArrayOf(0x90.toByte(), 0x00.toByte())
    val STATUS_FAILED = byteArrayOf(0x6F.toByte(), 0x00.toByte())
    val STATUS_UNKNOWN_COMMAND = byteArrayOf(0x6D.toByte(), 0x00.toByte())
}
