package com.basic.realstateapp.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.basic.realstateapp.R
import com.basic.realstateapp.core.model.Property
import com.basic.realstateapp.ui.components.CategoryRow
import com.basic.realstateapp.ui.components.HeaderSection
import com.basic.realstateapp.ui.components.PropertyCard
import com.basic.realstateapp.ui.components.SearchRow

@Composable
@Preview
fun MainScreen() {
    val listitems = remember { sampleProperties() }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(color = colorResource(R.color.lightGrey)),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {
        item { HeaderSection() }
        item { Spacer(modifier = Modifier.height(16.dp)) }
        item { SearchRow() }
        item { Spacer(modifier = Modifier.height(16.dp)) }
        item { CategoryRow() }
        items(items = listitems) { property ->
            PropertyCard(item = property)
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }

    }

}