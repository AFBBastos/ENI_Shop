package com.eniecole.eni_shop.ui.common

import android.R.attr.category
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

//@Composable
//fun EniShopFilterChip(modifier: Modifier = Modifier,
//                      label: String ) {
//
//    var selected by remember { mutableStateOf(false) }
//
//    FilterChip(
//        onClick = { selected = !selected },
//        label = {
//            Text(text = label)
//        },
//        selected = selected,
//        leadingIcon = if (selected) {
//            {
//                Icon(
//                    imageVector = Icons.Filled.Check,
//                    contentDescription = "Check icon",
//                    modifier = Modifier.size(FilterChipDefaults.IconSize),
//                )
//            }
//        } else {
//            null
//        },
//    )
//}

@Composable
fun EniShopFilterChip(modifier: Modifier = Modifier) {

    val categories = {""}

    LazyRow() { }


}