package com.triplink.app.ui.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.View
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import com.triplink.app.ui.theme.TripLinkTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AdminUsersFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                TripLinkTheme {
                    // You can reuse the UsersTab from AdminDashboardScreen
                    // or create a standalone screen here
                }
            }
        }
    }
}
