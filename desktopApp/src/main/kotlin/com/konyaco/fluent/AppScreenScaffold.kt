package com.konyaco.fluent

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.konyaco.fluent.component.*


/**
 * 应用的骨架，根视图，加载导航树
 */
@Composable
fun AppScreenScaffold(
    titleBarHeight: Dp,
    components: List<ComponentItem>,
    selectedItem: ComponentItem,
    setSelectedItem: (ComponentItem) -> Unit,
    bottomRoute: ComponentItem? = null,
    content: @Composable ColumnScope.() -> Unit,
) {

    Row(Modifier.fillMaxSize().padding(top = titleBarHeight)) {
        var expanded by remember { mutableStateOf(false) }

            SideNav(
                modifier = Modifier.fillMaxHeight(),
                expanded = expanded,
                onExpandStateChange = { expanded = it },
                title = {

                    Box(
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("表头", modifier = Modifier.align(Alignment.CenterStart))
                        Button(onClick = {}, modifier = Modifier.align(Alignment.CenterEnd)) {
                            Text("管理员模式")
                        }
                    }
                },
                /*autoSuggestionBox = {
                    TextField(
                        value = textFieldValue,
                        onValueChange = { textFieldValue = it },
                        placeholder = { Text("Search") },
                        modifier = Modifier.fillMaxWidth().focusHandle()
                    )
                },*/
                footer =
                    bottomRoute?.let {
                        {
                            NavigationItem(selectedItem, setSelectedItem, it)
                        }
                    }

            ) {
                components.forEach { navItem ->
                    NavigationItem(selectedItem, setSelectedItem, navItem)
                    if (navItem.name == "All samples") {
                        NavigationItemSeparator(modifier = Modifier.padding(vertical = 2.dp))
                    }
                }
            }

        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerLow,
        ) {
            OutlinedCard(
                modifier = Modifier.fillMaxHeight().weight(1f),
                colors = CardDefaults.outlinedCardColors(),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outlineVariant.copy(0.7f)
                ),
                shape = RoundedCornerShape(topStart = 8.dp),
                content = content
//                content = {
//                    AnimatedContent(selectedItemWithContent, Modifier.fillMaxSize(), transitionSpec = {
//                        (fadeIn(
//                            tween(
//                                FluentDuration.ShortDuration,
//                                easing = FluentEasing.FadeInFadeOutEasing,
//                                delayMillis = FluentDuration.QuickDuration
//                            )
//                        ) + slideInVertically(
//                            tween(
//                                FluentDuration.MediumDuration,
//                                easing = FluentEasing.FastInvokeEasing,
//                                delayMillis = FluentDuration.QuickDuration
//                            )
//                        ) { it / 5 }) togetherWith fadeOut(
//                            tween(
//                                FluentDuration.QuickDuration,
//                                easing = FluentEasing.FadeInFadeOutEasing,
//                                delayMillis = FluentDuration.QuickDuration
//                            )
//                        )
//                    }) {
//                        it.content?.invoke(it, navigator)
//                    }
//                }
            )
        }
    }
}


/**
 * 组合导航项组件
 *
 * 此组件用于显示一个导航项，以及根据当前选中的项来决定是否展开子项 它还负责在点击时更新选中的项，并切换子项的展开状态
 *
 * @param selectedItem 选中的导航项，即将导航到此页面
 * @param onSelectedItemChanged 当选中的导航项发生变化时的回调函数
 * @param selfNavItem 导航item自身
 */
@Composable
private fun NavigationItem(
    selectedItem: ComponentItem,
    onSelectedItemChanged: (ComponentItem) -> Unit,
    selfNavItem: ComponentItem,
) {
    val expandedItems = remember {
        mutableStateOf(false)
    }
    //点击导航时自然可以展开或折叠菜单
    //但如果是使用代码的方式修改selectedItem状态来做页面切换，自然就需要如下逻辑了
    LaunchedEffect(selectedItem) {
        if (selfNavItem != selectedItem) {
            val navItemAsGroup = "${selfNavItem.group}/${selfNavItem.name}/"
            if ((selectedItem.group + "/").startsWith(navItemAsGroup)) {
                expandedItems.value = true
            } else {
//                log.info{"不展开"}
            }
//            log.info{"旧item: $navItemAsGroup ; 即将更新item: ${selectedItem.group + "/"}"}
        } else {
//            log.info{"item相同"}
        }
    }
    SideNavItem(
        selectedItem == selfNavItem,
        onClick = {
            onSelectedItemChanged(selfNavItem)
            expandedItems.value = !expandedItems.value
        },
        icon = selfNavItem.icon?.let { { Icon(it, selfNavItem.name) } },
        content = { Text(selfNavItem.name) },
        expandItems = expandedItems.value,
        items = selfNavItem.items?.let {//导航item的子项目
            if (it.isNotEmpty()) {
                {
                    it.forEach { nestedItem ->
                        NavigationItem(
                            selectedItem = selectedItem,
                            onSelectedItemChanged = onSelectedItemChanged,
                            selfNavItem = nestedItem
                        )
                    }
                }
            } else {
                null
            }
        }
    )
}

