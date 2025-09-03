
package com.felix.expenseapplication.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.felix.expenseapplication.ui.theme.screens.budget.BudgetScreen
import com.felix.expenseapplication.ui.theme.screens.expenses.AddExpenseScreen
import com.felix.expenseapplication.ui.theme.screens.home.HomeScreen
import com.felix.expenseapplication.ui.theme.screens.login.LoginScreen
import com.felix.expenseapplication.ui.theme.screens.register.RegisterScreen
import com.felix.expenseapplication.ui.theme.screens.settings.SettingsScreen
import com.felix.expenseapplication.ui.theme.screens.splash.SplashScreen

@Composable
fun  AppNavHost(
    modifier: Modifier=Modifier,
    navController: NavHostController = rememberNavController(),

    startDestination:String=ROUTE_REGISTER
){
    NavHost(
        navController = navController,
        modifier=modifier,
        startDestination = startDestination
    )
    {
        composable(ROUTE_REGISTER){
            RegisterScreen(
                onLoginClick = {},
                onRegisterClick = {name,email,password->},
                navController = navController)
        }
        composable(ROUTE_LOGIN){
            LoginScreen(
                onLoginClick = {email,password->},
                onSignUpClick = {},
                navController=navController)
        }
        composable(ROUTE_HOME){
            HomeScreen(
                onAddClick = {},
                onReportsClick = {},
                onSettingsClick = {},
                onTransactionsClick = {},
                navController=navController)
        }
        composable(ROUTE_SPLASH){
            SplashScreen(
                onNavigateToHome = {},
                navController=navController)
        }
        composable(ROUTE_SETTINGS){
            SettingsScreen(
                onCurrencyClick = {},
                onLogoutClick = {},
                onProfileClick = {},
                onThemeToggle = {},
                navController=navController)
        }
        composable(ROUTE_BUDGET){
            BudgetScreen(
                budgetLimit =5000.0 ,
                currentSpent=3000.0,
                onSetBudget = {},
                totalBudget =10000.0,
                navController=navController)
        }
        composable(ROUTE_EXPENSES){
            AddExpenseScreen(
                onCancelClick = {},
                onSaveClick = {title,amount,category,paymentMethod,notes->},
                navController=navController)
        }
    }
}