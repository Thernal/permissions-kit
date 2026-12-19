package io.thernal.permissionskit.permissions.impl.presentation

import androidx.compose.runtime.Composable
import io.thernal.permissionskit.permissions.api.domain.AppPermission
import io.thernal.permissionskit.permissions.api.presentation.MultiPermissionState
import io.thernal.permissionskit.permissions.api.presentation.PermissionStateProvider

internal object DesktopPermissionStateProvider : PermissionStateProvider {
    @Composable
    override fun rememberPermissionState(permissions: List<AppPermission>): MultiPermissionState {
        return rememberPermissionStates(platform = DesktopPermissionPlatform, permissions = permissions)
    }
}
