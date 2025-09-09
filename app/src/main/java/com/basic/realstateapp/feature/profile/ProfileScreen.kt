package com.basic.realstateapp.feature.profile

import android.R.attr.text
import android.icu.number.Scale
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.basic.realstateapp.R
import com.basic.realstateapp.ui.components.OptionRow
import com.basic.realstateapp.ui.components.TopBar

@Composable
fun ProfileScreen(navController: NavController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(R.color.lightGrey)),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {
        item {
            TopBar(onBack = { navController.navigateUp() })
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
        item {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Image(
                    painter = painterResource(id = R.drawable.profile),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(16.dp)
                        .size(100.dp)
                        .height(220.dp)
                        .clip(RoundedCornerShape(30.dp))
                )
            }
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "John Doe",
                    fontSize = 20.sp,
                    color = colorResource(R.color.black),
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "+91 34256728239",
                    fontSize = 16.sp,
                    color = colorResource(R.color.black),
                    fontWeight = FontWeight.Normal
                )
                Text(
                    text = "saBVYGDVSYDA@gmaids.com",
                    fontSize = 16.sp,
                    color = colorResource(R.color.black),
                    fontWeight = FontWeight.Normal
                )
            }
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
        item { OptionRow("Account Information") }
        item { OptionRow("Security") }
        item { OptionRow("Notification") }
        item { OptionRow("Language") }
        item { OptionRow("Terms and Conditions") }
        item { OptionRow("Privacy Policy") }
    }
}

@Composable
@Preview
fun ProfileScreenPreview() {
    val navController = NavController(LocalContext.current)
    ProfileScreen(navController)
}

