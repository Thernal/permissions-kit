package io.thernal.permissionskit.permissions.impl.presentation

import io.thernal.permissionskit.permissions.api.domain.AppPermission
import io.thernal.permissionskit.permissions.api.domain.PermissionStatus
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class DesktopPermissionPlatformTest {
    @Test
    fun `every permission is granted before anything is read`() {
        AppPermission.entries.forEach { permission ->
            assertEquals(PermissionStatus.Granted, DesktopPermissionPlatform.peek(permission))
        }
    }

    @Test
    fun `a request leaves every permission granted`() {
        runTest {
            DesktopPermissionPlatform.request(AppPermission.entries)

            AppPermission.entries.forEach { permission ->
                assertEquals(PermissionStatus.Granted, DesktopPermissionPlatform.status(permission))
            }
        }
    }
}
