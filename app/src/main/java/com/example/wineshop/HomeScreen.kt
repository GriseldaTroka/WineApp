package com.example.wineshop

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    wines: List<Wine>,
    cartCount: Int,
    onWineClick: (Wine) -> Unit,
    onCartClick: () -> Unit
) {
    val wTop = wines.getOrNull(0)
    val wRight = wines.getOrNull(1)

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Outlined.FavoriteBorder, contentDescription = "Fav", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        bottomBar = {
            BottomNavBar(cartCount = cartCount, onCart = onCartClick)
        }
    ) { padding ->
        WineBackground {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                if (wTop != null) {
                    CircleWineCard(
                        wine = wTop,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(start = 18.dp, top = 40.dp),
                        onClick = { onWineClick(wTop) }
                    )
                }

                if (wTop != null) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(start = 22.dp, top = 240.dp)
                            .width(210.dp)
                    ) {
                        Text(
                            text = wTop.name,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Dry red wine made\nfrom Saperavi grape.\nRich & bold taste.",
                            color = Color.White.copy(alpha = 0.75f),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                if (wRight != null) {
                    CircleWineCard(
                        wine = wRight,
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(end = 18.dp)
                            .offset(y = 30.dp),
                        onClick = { onWineClick(wRight) },
                        smallDotTopRight = true
                    )
                }

                if (wRight != null) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(start = 22.dp)
                            .offset(y = 230.dp)
                            .width(230.dp)
                    ) {
                        Text(
                            text = wRight.name,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Rose wine with fresh\nfruity aroma.\nBest served chilled.",
                            color = Color.White.copy(alpha = 0.75f),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CircleWineCard(
    wine: Wine,
    modifier: Modifier,
    onClick: () -> Unit,
    smallDotTopRight: Boolean = false
) {
    Box(
        modifier = modifier
            .size(170.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick)
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = CardWhite,
            shape = CircleShape,
            shadowElevation = 10.dp
        ) { }

        Box(
            modifier = Modifier
                .size(26.dp)
                .align(if (smallDotTopRight) Alignment.TopEnd else Alignment.TopStart)
                .padding(14.dp)
                .clip(CircleShape)
        ) {
            Surface(color = WineBg, shape = CircleShape) { }
        }

        Image(
            painter = painterResource(id = wine.imageRes),
            contentDescription = wine.name,
            modifier = Modifier
                .align(Alignment.Center)
                .height(140.dp),
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
private fun BottomNavBar(cartCount: Int, onCart: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = CardWhite,
            shadowElevation = 10.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 22.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.Home, contentDescription = "Home", tint = WineDark)
                Icon(Icons.Outlined.Search, contentDescription = "Search", tint = WineDark)

                IconButton(onClick = onCart) {
                    BadgedBox(
                        badge = {
                            if (cartCount > 0) Badge { Text(cartCount.toString()) }
                        }
                    ) {
                        Icon(Icons.Filled.ShoppingCart, contentDescription = "Cart", tint = WineDark)
                    }
                }

                Icon(Icons.Filled.Person, contentDescription = "Profile", tint = WineDark)
            }
        }
    }
}