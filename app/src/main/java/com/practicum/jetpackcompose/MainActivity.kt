package com.practicum.jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            ContactDetails(Contact(
                name = "Евгений",
                surname = "Андреевич",
                familyName = "Лукашин",
                imageRes = null,
                isFavorite = true,
                phone = "+7 495 495 95 95",
                address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                email = "email@email.com"
            ))

        }
    }

    @Composable
    fun RoundInitials(initials: String) {
        Box(
            modifier = Modifier.padding(vertical = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter =painterResource(id = R.drawable.cirlce),
                contentDescription = null,
                colorFilter = ColorFilter.tint(Color.LightGray)
            )
            Text(
                text = initials
            )
        }
    }

    @Composable
    fun ContactDetails(contact: Contact) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if(contact.imageRes != null){
                Image(
                    modifier = Modifier.padding(vertical = 16.dp),
                    painter = painterResource(id = R.drawable.images),
                    contentDescription = null)
            }else{
                RoundInitials("${contact.name.take(1)}${contact.familyName.take(1)}")
            }
            Text("${contact.name} ${contact.surname.orEmpty()}",
                style = TextStyle(
                    fontWeight = FontWeight.Bold
                )
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    contact.familyName,
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    ))
                if(contact.isFavorite){
                    Image(
                        modifier = Modifier
                            .padding(start = 8.dp),
                        painter = painterResource(android.R.drawable.star_big_on),
                        contentDescription = null)
                }
            }
            Column(
                modifier = Modifier
                    .padding(top = 40.dp)
            ) {
                Text(
                    "${stringResource(id = R.string.phone)}:  ${contact.phone}",
                    modifier = Modifier
                        .padding(start = 100.dp,))
                Row(modifier = Modifier
                    .padding(start = 117.dp, top = 20.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    Text("${stringResource(id = R.string.address)}:  ")
                    Text(contact.address)
                }
                if (contact.email != null){Text("${stringResource(id = R.string.email)}:  ${contact.email}",
                    modifier = Modifier
                        .padding(start = 117.dp, top = 20.dp))
                }
            }
        }
    }

    @Preview(name = "portrait", showSystemUi = true)
    @Composable
    fun ContactPreview() {
       ContactDetails(Contact(
           name = "Евгений",
           surname = "Андреевич",
           familyName = "Лукашин",
           imageRes = null,
           isFavorite = true,
           phone = "+7 495 495 95 95",
           address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
           email = "email@email.com"
       ))
    }

    @Preview(name = "portrait", showSystemUi = true)
    @Composable
    fun AnotherContactPreview() {
        ContactDetails(Contact(
            name = "Евгений",
            surname = null,
            familyName = "Лукашин",
            imageRes = 1,
            isFavorite = false,
            phone = "+7 495 495 95 95",
            address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
            email = null
        ))
    }

}