package com.example.app.products

import android.R.attr.contentDescription
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.app.R
import com.example.app.data.ProductViewModel

//create an addproduct screen
//scaffold-topbar
//add product text
//textfields-name,price,description and image
//save product button


//
//@Composable
//fun AddProductScreen() {
//    var name by remember { mutableStateOf("") }
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = {
//                    Text("Add Product", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
//                },
//                colors = TopAppBarDefaults.topAppBarColors(
//                    containerColor = Color.White,
//                    titleContentColor = Color.Blue,
//                    actionIconContentColor = Color.Blue
//                )
//            )
//        }
//    ) { innerPadding ->
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(Color(0xFFF8F9FA))
//                .padding(innerPadding)
//                .padding(horizontal = 16.dp)
//        ){
//            OutlinedTextField(
//                val
//            )
//
//        }
//    }
//}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductScreen(navController: NavHostController) {
    var productname by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    //image picker launcher
    val imagePickerLauncher= rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ){
        uri: Uri? ->
        imageUri=uri
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Product") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment =Alignment.CenterHorizontally
        ) {

            OutlinedTextField(
                value = productname,
                onValueChange = { productname = it },
                label = { Text("Product Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Price") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth()
            )

            Card(
                modifier = Modifier
                    .size(140.dp)
                    .clickable{imagePickerLauncher.launch("image/*")},
                shape = CircleShape
            ) {
                AsyncImage(
                    model=imageUri?:R.drawable.company_logo,
                    contentDescription = "product",
                    modifier = Modifier.size(140.dp),
                    contentScale = ContentScale.Crop
                )
            }

            OutlinedButton(onClick = {imagePickerLauncher.launch("image/*")}) {
                Text("Choose an Image")
            }
            val context=LocalContext.current
            val myproductviewmodel= ProductViewModel(navController,context)

            Button(
                onClick = {
                    myproductviewmodel.uploadProduct(
                        imageUri=imageUri,
                        name = productname,
                        price = price,
                        description=description
                    )
//                    clear the textfields
                    productname=""
                    price=""
                    description=""
                    imageUri=null
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Product")
            }


        }
    }
}
@Preview(showBackground = true)
@Composable
fun addproductscreenPreview(){
    AddProductScreen(rememberNavController())
}