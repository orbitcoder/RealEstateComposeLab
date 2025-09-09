package com.basic.realstateapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.basic.realstateapp.R
import com.basic.realstateapp.core.model.Property
import com.basic.realstateapp.core.util.getDrawableId

@Composable
fun PropertyCard(item: Property) {
    val white = colorResource(R.color.white)
    val blue = colorResource(R.color.blue)
    val black = colorResource(R.color.black)
    val grey = colorResource(R.color.grey)
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(320.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(color = white)
    ) {
        Box {
            Image(
                painter = painterResource(getDrawableId(item.pickPath)),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(12.dp)
                    .background(white)
                    .clip(RoundedCornerShape(30.dp)),
                contentScale = ContentScale.Crop
            )
            Text(
                text = "$${item.price}/mo",
                color = white,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                modifier = Modifier
                    .padding(
                        start = 18.dp,
                        bottom = 18.dp
                    )
                    .align(Alignment.BottomStart)
                    .clip(RoundedCornerShape(50.dp))
                    .background(blue)
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(30.dp))
                    .background(white)
                    .padding(16.dp)
            ) {

                Text(
                    text = "${item.title}",
                    color = black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = "${item.description}",
                    color = grey,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Thin,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween

                ) {
                    metaChip(icon = R.drawable.bed, text = "${item.bed} Beds")
                    metaChip(icon = R.drawable.bath, text = "${item.bath} Bath")
                    metaChip(
                        icon = R.drawable.garage,
                        text = if (item.isGarage) "Car Garage" else "No Garage"
                    )
                    metaChip(icon = R.drawable.size, text = "${item.size} sqft")
                }


            }
    }
}

@Preview
@Composable
fun PropertyCardPreview() {
    val property = Property(
        type = "",
        title = "Modern Family Home",
        address = "123 Main St, Springfield",
        pickPath = "pic_1",
        price = 350_000,
        bed = 4,
        bath = 3,
        size = 2500,
        isGarage = true,
        score = 4.5,
        description = "A beautiful modern family home located in the heart of Springfield with spacious rooms and a large backyard."
    )
    PropertyCard(item = property)
}

