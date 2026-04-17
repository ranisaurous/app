package com.example.app.products

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.app.data.ProductViewModel
import com.example.app.models.ProductModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(navController: NavHostController){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("PRODUCT LIST") },
                colors = topAppBarColors(
                    containerColor = Color.Magenta,

                )
            )
        }
    ) {
        innerpadding->
        var context=LocalContext.current
        var myproductViewModel= ProductViewModel(navController,context)
        val product=remember { mutableStateOf(ProductModel("","","",""))}

        val products = remember { mutableStateListOf<ProductModel>() }
        LaunchedEffect(Unit) {
            myproductViewModel.allProducts(product,products)
        }

        LazyColumn(
            modifier = Modifier
                .padding(innerpadding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(products){productItem->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp),
                    shape= RoundedCornerShape(12.dp)
                ) {
                    //image preview
                    AsyncImage(
                        model = productItem.imageUrl,
                        contentDescription = "product",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                    )
                    Text(
                        text = productItem.name,
                        fontSize = 18.sp
                    )
                    Text(
                        text = "{PRICE: Ksh{productItem.price}"
                    )
                    Text(
                        text = productItem.description
                    )
                }
            }
        }
    }
}
@Preview
@Composable
fun productListScreenPreview(){
    ProductListScreen(rememberNavController())
}