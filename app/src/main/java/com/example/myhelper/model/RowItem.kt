package com.example.myhelper.model


/** One generic row used by bookings, jobs, documents, reviews, chat list, categories... */
data class RowItem(val title: String, val subtitle: String, val trailing: String = "")