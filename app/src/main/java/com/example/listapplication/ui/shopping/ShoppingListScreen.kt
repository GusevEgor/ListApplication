package com.example.listapplication.ui.shopping

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listapplication.domain.ShoppingItem
import com.example.listapplication.ui.theme.ListApplicationTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingListScreen(
    items: List<ShoppingItem>,
    onAdd: (String) -> Unit,
    onRename: (Long, String) -> Unit,
    onCompletedChange: (Long, Boolean) -> Unit,
    onDelete: (Long) -> Unit
) {
    var itemBeingEdited by remember { mutableStateOf<ShoppingItem?>(null) }
    var isAddDialogVisible by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Список покупок") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { isAddDialogVisible = true }) {
                Icon(imageVector = AddIcon, contentDescription = "Добавить покупку")
            }
        }
    ) { innerPadding ->
        if (items.isEmpty()) {
            EmptyShoppingList(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                onAddClick = { isAddDialogVisible = true }
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item(key = "top_spacing") {
                    Spacer(modifier = Modifier.size(4.dp))
                }
                items(items = items, key = ShoppingItem::id) { item ->
                    ShoppingListItem(
                        item = item,
                        onCompletedChange = { onCompletedChange(item.id, it) },
                        onEdit = { itemBeingEdited = item },
                        onDelete = { onDelete(item.id) }
                    )
                }
                item(key = "bottom_spacing") {
                    Spacer(modifier = Modifier.size(80.dp))
                }
            }
        }
    }

    if (isAddDialogVisible) {
        ItemDialog(
            title = "Новая покупка",
            confirmButtonText = "Добавить",
            onDismiss = { isAddDialogVisible = false },
            onConfirm = { name ->
                onAdd(name)
                isAddDialogVisible = false
            }
        )
    }

    itemBeingEdited?.let { item ->
        ItemDialog(
            title = "Изменить покупку",
            confirmButtonText = "Сохранить",
            initialValue = item.name,
            onDismiss = { itemBeingEdited = null },
            onConfirm = { name ->
                onRename(item.id, name)
                itemBeingEdited = null
            }
        )
    }
}

@Composable
private fun ShoppingListItem(
    item: ShoppingItem,
    onCompletedChange: (Boolean) -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = item.isCompleted,
                onCheckedChange = onCompletedChange
            )
            Text(
                text = item.name,
                modifier = Modifier.weight(1f),
                color = if (item.isCompleted) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                textDecoration = if (item.isCompleted) {
                    TextDecoration.LineThrough
                } else {
                    TextDecoration.None
                },
                style = MaterialTheme.typography.bodyLarge
            )
            IconButton(onClick = onEdit) {
                Icon(imageVector = EditIcon, contentDescription = "Изменить ${item.name}")
            }
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = DeleteIcon,
                    contentDescription = "Удалить ${item.name}",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
private fun EmptyShoppingList(
    modifier: Modifier = Modifier,
    onAddClick: () -> Unit
) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Список пока пуст",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = "Добавьте первую покупку",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Button(onClick = onAddClick) {
                Text("Добавить")
            }
        }
    }
}

@Composable
private fun ItemDialog(
    title: String,
    confirmButtonText: String,
    initialValue: String = "",
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var name by remember(initialValue) { mutableStateOf(initialValue) }
    val normalizedName = name.trim()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            TextField(
                value = name,
                onValueChange = { name = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Название") },
                singleLine = true
            )
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirm(normalizedName) },
                enabled = normalizedName.isNotEmpty()
            ) {
                Text(confirmButtonText)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена")
            }
        }
    )
}

private val AddIcon: ImageVector = ImageVector.Builder(
    name = "Add",
    defaultWidth = 24.dp,
    defaultHeight = 24.dp,
    viewportWidth = 24f,
    viewportHeight = 24f
).apply {
    path(fill = androidx.compose.ui.graphics.SolidColor(Color.Black)) {
        moveTo(19f, 13f)
        horizontalLineTo(13f)
        verticalLineTo(19f)
        horizontalLineTo(11f)
        verticalLineTo(13f)
        horizontalLineTo(5f)
        verticalLineTo(11f)
        horizontalLineTo(11f)
        verticalLineTo(5f)
        horizontalLineTo(13f)
        verticalLineTo(11f)
        horizontalLineTo(19f)
        close()
    }
}.build()

private val EditIcon: ImageVector = ImageVector.Builder(
    name = "Edit",
    defaultWidth = 24.dp,
    defaultHeight = 24.dp,
    viewportWidth = 24f,
    viewportHeight = 24f
).apply {
    path(fill = androidx.compose.ui.graphics.SolidColor(Color.Black)) {
        moveTo(3f, 17.25f)
        verticalLineTo(21f)
        horizontalLineTo(6.75f)
        lineTo(17.81f, 9.94f)
        lineTo(14.06f, 6.19f)
        close()
        moveTo(20.71f, 7.04f)
        curveTo(21.1f, 6.65f, 21.1f, 6.02f, 20.71f, 5.63f)
        lineTo(18.37f, 3.29f)
        curveTo(17.98f, 2.9f, 17.35f, 2.9f, 16.96f, 3.29f)
        lineTo(15.13f, 5.12f)
        lineTo(18.88f, 8.87f)
        close()
    }
}.build()

private val DeleteIcon: ImageVector = ImageVector.Builder(
    name = "Delete",
    defaultWidth = 24.dp,
    defaultHeight = 24.dp,
    viewportWidth = 24f,
    viewportHeight = 24f
).apply {
    path(fill = androidx.compose.ui.graphics.SolidColor(Color.Black)) {
        moveTo(6f, 19f)
        curveTo(6f, 20.1f, 6.9f, 21f, 8f, 21f)
        horizontalLineTo(16f)
        curveTo(17.1f, 21f, 18f, 20.1f, 18f, 19f)
        verticalLineTo(7f)
        horizontalLineTo(6f)
        close()
        moveTo(8f, 9f)
        horizontalLineTo(16f)
        verticalLineTo(19f)
        horizontalLineTo(8f)
        close()
        moveTo(15.5f, 4f)
        lineTo(14.5f, 3f)
        horizontalLineTo(9.5f)
        lineTo(8.5f, 4f)
        horizontalLineTo(5f)
        verticalLineTo(6f)
        horizontalLineTo(19f)
        verticalLineTo(4f)
        close()
    }
}.build()

@Preview(showBackground = true)
@Composable
private fun ShoppingListPreview() {
    ListApplicationTheme {
        ShoppingListScreen(
            items = listOf(
                ShoppingItem(id = 1, name = "Молоко"),
                ShoppingItem(id = 2, name = "Хлеб", isCompleted = true)
            ),
            onAdd = {},
            onRename = { _, _ -> },
            onCompletedChange = { _, _ -> },
            onDelete = {}
        )
    }
}
