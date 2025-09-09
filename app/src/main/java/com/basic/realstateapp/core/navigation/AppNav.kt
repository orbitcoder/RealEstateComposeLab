package com.basic.realstateapp.core.navigation

import android.R.attr.contentDescription
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode.Companion.Screen
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.basic.realstateapp.R
import com.basic.realstateapp.feature.home.MainScreen
import com.basic.realstateapp.feature.profile.ProfileScreen
import com.basic.realstateapp.feature.splash.SplashScreen

@Composable
fun AppNav() {
    val navcontroller = rememberNavController()
    val backStack by navcontroller.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route
    val showBottomBar = currentRoute in bottomDestinations.map { it.route }
    Scaffold(
        containerColor = colorResource(R.color.lightGrey),
        contentWindowInsets = WindowInsets(left = 0)
    ) { inner ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
        ) {
            NavHost(
                startDestination = "splash",
                modifier = Modifier.fillMaxSize(),
                navController = navcontroller,
            ) {
                composable(route = "splash") {
                    SplashScreen(omStartClick = {
                        navcontroller.navigate(route = AppScreen.Home.route) {
                            popUpTo(route = "splash") { inclusive = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    })
                }
                composable(route = AppScreen.Home.route) {
                    MainScreen()
                }
                composable(route = AppScreen.Profile.route) {
                    ProfileScreen(navcontroller)
                }
            }
            if (showBottomBar) {
                BottomBar(
                    navcontroller = navcontroller,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .navigationBarsPadding()
                        .padding(16.dp)

                )
            }
        }
    }

}


sealed class AppScreen(val route: String, val title: String, val icon: Int) {
    object Home : AppScreen("home", "Home", R.drawable.bottom_btn1)
    object Explorer : AppScreen("explorer", "Explorer", R.drawable.bottom_btn2)
    object Bookmark : AppScreen("bookmark", "Bookmark", R.drawable.bottom_btn3)
    object Profile : AppScreen("profile", "Profile", R.drawable.bottom_btn4)
}

private val bottomDestinations = listOf<AppScreen>(
    AppScreen.Home, AppScreen.Explorer, AppScreen.Bookmark, AppScreen.Profile
)

@Composable
private fun BottomBar(navcontroller: NavHostController, modifier: Modifier) {
    val backStackEntry by navcontroller.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    NavigationBar(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(50.dp))
            .background(color = colorResource(R.color.black))
            .height(70.dp)
            .padding(all = 4.dp),
        containerColor = Color.Transparent,
        tonalElevation = 0.dp
    ) {
        bottomDestinations.forEach { screen ->
            val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (!selected) {
                        navcontroller.navigate(screen.route) {
                            popUpTo(navcontroller.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                if (selected) colorResource(R.color.blue) else Color.Transparent
                            ), contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = screen.icon),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                },
                alwaysShowLabel = false,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Unspecified,
                    unselectedIconColor = Color.Unspecified,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

@Composable
@Preview
fun BottomBarPreview() {
    val navcontroller = rememberNavController()
    BottomBar(navcontroller = navcontroller, modifier = Modifier.fillMaxWidth())
}