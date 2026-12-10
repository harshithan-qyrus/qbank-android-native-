package com.qyrus.qbank.android.ui.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.qyrus.qbank.android.QBankApplication

@Composable
fun qbankApplication(): QBankApplication =
    LocalContext.current.applicationContext as QBankApplication

class SimpleViewModelFactory(private val create: () -> ViewModel) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = create() as T
}

@Composable
inline fun <reified VM : ViewModel> rememberViewModel(
    storeOwner: ViewModelStoreOwner = LocalViewModelStoreOwner.current!!,
    crossinline create: (QBankApplication) -> VM,
): VM {
    val app = qbankApplication()
    return viewModel(viewModelStoreOwner = storeOwner, factory = SimpleViewModelFactory { create(app) })
}
