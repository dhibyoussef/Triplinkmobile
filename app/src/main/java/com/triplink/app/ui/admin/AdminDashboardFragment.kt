package com.triplink.app.ui.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import com.triplink.app.ui.screen.AdminDashboardScreen
import com.triplink.app.ui.theme.TripLinkTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AdminDashboardFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                TripLinkTheme {
                    AdminDashboardScreen(
                        onNavigateBack = {
                            findNavController().navigateUp()
                        },
                        onNavigateToDestinationAdd = TODO(),
                        onNavigateToDestinationEdit = TODO(),
                        onNavigateToUserDetails = TODO(),
                        viewModel = TODO()
                    )
                }
            }
        }
    }
}
