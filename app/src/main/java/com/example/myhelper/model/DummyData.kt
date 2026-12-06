package com.example.myhelper.model
import com.example.myhelper.model.RowItem
import com.example.myhelper.model.Worker

/** Temporary fake data. Replace with Firebase / your backend later. */
object DummyData {
    val workers = listOf(
        Worker("w1", "Ramesh Patil", "Mechanic", 4.8f, 124, 1.2, 18.5250, 73.8500, true, "8 yrs • Bosch Brand Training"),
        Worker("w2", "Sanjay More", "Electrician", 4.5f, 80, 2.4, 18.5180, 73.8650, true, "5 yrs • ITI Diploma"),
        Worker("w3", "Amit Jadhav", "Mechanic", 4.2f, 45, 3.1, 18.5300, 73.8400, false, "3 yrs • Experience only"),
        Worker("w4", "Vijay Kale", "Plumber", 4.6f, 67, 1.9, 18.5100, 73.8600, true, "6 yrs • Diploma Certificate"),
        Worker("w5", "Sunil Shinde", "AC Repair", 4.9f, 210, 4.0, 18.5400, 73.8800, true, "10 yrs • Brand Training")
    )
    val categories = listOf("Mechanic", "Electrician", "Plumber", "Carpenter", "Painter", "AC Repair")

    val reviews = listOf(
        RowItem("Priya S.  ★ 5", "Fixed my bike in 30 minutes. Very polite."),
        RowItem("Rahul K.  ★ 4", "Good work, came a little late."),
        RowItem("Neha D.  ★ 5", "Honest pricing and clean work.")
    )
}