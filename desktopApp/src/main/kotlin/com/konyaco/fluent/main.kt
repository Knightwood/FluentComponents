package com.konyaco.fluent

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.konyaco.fluent.icons.Icons
import com.konyaco.fluent.icons.regular.Home
import com.konyaco.fluent.icons.regular.Info

val a1 = ComponentItem(id = 1, name = "主页", icon = Icons.Default.Home)
val a2 = ComponentItem(id = 2, name = "组件库", icon = Icons.Default.Info)
val menus = listOf(
    a1, a2
)

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "FluentComponents",
    ) {
        Surface {
            var selectedItem by remember { mutableStateOf(a1) }
            AppScreenScaffold(
                0.dp,
                menus,
                selectedItem = selectedItem,
                setSelectedItem = { selectedItem = it },
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.fillMaxSize()
                ) {
                }
            }
        }
    }
}

@Immutable
class ComponentItem(
    val id: Int,
    val name: String = "",
    val description: String = "",
    val group: String = "", //类型不可以为null，会导致侧边栏二级菜单无法展开
    val icon: ImageVector? = null,
    val items: List<ComponentItem>? = null,
    val content: (@Composable ComponentItem.(navigator: ComponentNavigator) -> Unit)? = null,
) {
    fun isSelected(other: ComponentItem): Boolean {
        val b = other.id == id
        if (b) return true
        return items?.any { it.isSelected(other) } ?: false
    }
}

fun interface ComponentNavigator {
    fun navigate(componentItem: ComponentItem)

}
