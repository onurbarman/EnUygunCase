package com.onurbarman.enuyguncase.ui.navigation.bottombar

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.onurbarman.enuyguncase.ui.navigation.destination.AppDestination
import com.onurbarman.enuyguncase.ui.theme.EnUygunCaseTheme

@Composable
fun BottomBarNavigation(
    selectedItemIndex: Int,
    onNavigationItemClick: (AppDestination, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.primary
    ) {
        BottomBarNavigationItem.entries.forEachIndexed { index, item ->
            NavigationBarItem(
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.secondary,
                    unselectedIconColor = MaterialTheme.colorScheme.onPrimary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                ),
                icon = {
                    Icon(
                        modifier = Modifier.size(27.dp),
                        imageVector = item.icon,
                        contentDescription = stringResource(item.titleResId)
                    )
                },
                selected = selectedItemIndex == index,
                onClick = { onNavigationItemClick(item.route, index) }
            )
        }
    }
}

@Preview
@Composable
private fun BottomNavigationBarPreview() {
    EnUygunCaseTheme {
        BottomBarNavigation(
            modifier = Modifier,
            selectedItemIndex = 0,
            onNavigationItemClick = { _, _ -> }
        )
    }
}