package com.example.playgroundmusicplayer.ui.base.customviewmodel

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.RememberObserver
import androidx.compose.runtime.Stable
import androidx.compose.runtime.currentCompositeKeyHash
import androidx.compose.runtime.remember
import androidx.lifecycle.HasDefaultViewModelProviderFactory
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.eventFlow
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.CompletableJob
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.InternalCoroutinesApi
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus

@Composable
fun rememberViewModelStoreOwner(key: Any?): ViewModelStoreOwner {
    val viewModelKey = "rememberViewModelStoreOwner#" + currentCompositeKeyHash.toString(32)
    val localLifecycle = LocalLifecycleOwner.current.lifecycle
    val currentViewModelStore = LocalViewModelStoreOwner.current
    val viewModelStoreOwnerVM = viewModel<ViewModelStoreOwnerVM> {
        ViewModelStoreOwnerVM()
    }
    val viewModelStoreOwner = viewModelStoreOwnerVM.get(viewModelKey, key, localLifecycle)

    remember {
        object : RememberObserver {
            override fun onAbandoned() {
                viewModelStoreOwnerVM.detachComposable(viewModelKey)
            }

            override fun onForgotten() {
                viewModelStoreOwnerVM.detachComposable(viewModelKey)
            }

            override fun onRemembered() {
                viewModelStoreOwnerVM.attachComposable(viewModelKey)
            }
        }
    }

    return remember(currentViewModelStore, viewModelStoreOwner) {
        if (currentViewModelStore is HasDefaultViewModelProviderFactory) {
            object : ViewModelStoreOwner by viewModelStoreOwner,
                HasDefaultViewModelProviderFactory by currentViewModelStore {}
        } else {
            viewModelStoreOwner
        }
    }
}

@Composable
fun WithViewModelStoreOwner(key: Any?, content: @Composable () -> Unit) {
    CompositionLocalProvider(
        value = LocalViewModelStoreOwner provides rememberViewModelStoreOwner(key), content = content
    )
}

@Stable
private class ViewModelStoreOwnerVM : ViewModel() {
    private var attachedComposables = mapOf<String, AttachedComposable>()

    fun get(hashKey: String, key: Any?, lifecycle: Lifecycle) = attachedComposables[hashKey]?.let {
        it.update(key, lifecycle)
        it.viewModelStoreOwner
    } ?: run {
        val attachedComposable = AttachedComposable(hashKey, key, lifecycle)
        attachedComposables += hashKey to attachedComposable
        attachedComposable.viewModelStoreOwner
    }

    fun attachComposable(hashKey: String) {
        attachedComposables[hashKey]?.attachComposable()
    }

    fun detachComposable(hashKey: String) {
        attachedComposables[hashKey]?.detachComposable()
    }

    override fun onCleared() {
        attachedComposables.keys.forEach {
            dispose(it)
        }
        super.onCleared()
    }

    private fun dispose(hashKey: String) {
        Log.d("ON_CLEARED_VM", "CLEARED...")
        attachedComposables[hashKey]?.let {
            it.clear()
            attachedComposables -= hashKey
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class, InternalCoroutinesApi::class)
    private inner class AttachedComposable(
        private val hashKey: String,
        private var key: Any?,
        initialLifecycle: Lifecycle
    ) {
        val viewModelStoreOwner = object : ViewModelStoreOwner {
            override val viewModelStore: ViewModelStore
                get() = ViewModelStore()

        }

        private val supervisorJob: CompletableJob = SupervisorJob()
        private val scope: CoroutineScope = viewModelScope + supervisorJob
        private val attachedLifecycle = MutableStateFlow<Lifecycle?>(initialLifecycle)
        private val isAttachedToComposable = MutableSharedFlow<Boolean>()

        init {
            scope.launch {
                attachedLifecycle.flatMapLatest { lifecycle -> lifecycle?.eventFlow ?: emptyFlow() }
                    .collectLatest {
                        if (it == Lifecycle.Event.ON_DESTROY) {
                            attachedLifecycle.update { null }
                        }
                    }
            }
            scope.launch {
                isAttachedToComposable.collectLatest { isAttached ->
                    when {
                        isAttached || attachedLifecycle.value == null -> return@collectLatest
                        attachedLifecycle.value?.currentState == Lifecycle.State.RESUMED -> {
                            dispose(hashKey)
                        }

                        else -> {
                            attachedLifecycle.flatMapLatest { lifecycle ->
                                lifecycle?.eventFlow ?: emptyFlow()
                            }
                                .firstOrNull { it == Lifecycle.Event.ON_RESUME }
                                ?: return@collectLatest
                            dispose(hashKey)
                        }
                    }
                }
            }
        }

        fun clear() {
            supervisorJob.cancelChildren()
            viewModelStoreOwner.viewModelStore.clear()
        }

        fun update(key: Any?, lifecycle: Lifecycle) {
            if (key != this.key) {
                this.key = key
                viewModelStoreOwner.viewModelStore.clear()
            }
            attachedLifecycle.update { lifecycle }
        }

        fun attachComposable() {
            scope.launch {
                isAttachedToComposable.emit(true)
            }
        }

        fun detachComposable() {
            scope.launch { isAttachedToComposable.emit(false) }
        }
    }
}