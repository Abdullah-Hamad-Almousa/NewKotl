package com.mysticbyte.newkotl

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mysticbyte.newkotl.data.NoteItem
import com.mysticbyte.newkotl.data.NotesRepoImpl
import com.mysticbyte.newkotl.data.dBfactory
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun noteApp (dbFactory: dBfactory) {

    val newkotlDatabase = remember { dbFactory.createDatabase() }
    val notesRepo = remember { NotesRepoImpl(newkotlDatabase.notesDao()) }

    val scope = rememberCoroutineScope()


    var updated by remember { mutableStateOf(false) }


    var notes = remember { mutableStateListOf<NoteItem>() }


    LaunchedEffect(updated) {
        scope.launch {
            notesRepo.getAll().let {
                //Fetch from db
                notes.clear()
                notes.addAll(it)
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF232323))
    ) {

        Box(
            modifier = Modifier
                .padding(17.dp)
                .align(Alignment.Center)
        ) {

            Scaffold(
                topBar = {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Black,
                        ),
                        title = {
                            Text("Room Db Notes App", color = Color.Blue)
                        }, actions = {})
                }
            ) { innerPadding ->
                Column(
                    modifier = Modifier.padding(innerPadding)
                ) {
                    NoteInput { newItem ->
                        scope.launch {
                            //insert in db
                            notesRepo.insert(
                                NoteItem(
                                    title = newItem,
                                    description = "${newItem} Desc"
                                )
                            )
                            updated = !updated
                        }
                    }
                    NoteItems(notes, onDelete = { item ->
                        scope.launch {
                            //delete in db
                            notesRepo.delete(item)
                            updated = !updated
                        }
                    })

                }

            }

        }
    }
}

@Composable
private fun NoteInput(onAdd: (String) -> Unit) {
    Row(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
    ) {
        var text by remember { mutableStateOf("") }
        OutlinedTextField(
            value = text,
            modifier = Modifier.weight(1f),
            onValueChange = {
                text = it
            }
        )
        Spacer(modifier = Modifier.width(16.dp))
        Button(onClick = {
            if (text.isNotBlank()) {
                onAdd(text)
                text = ""
            }
        }) {
            Text("Add")
        }
    }
}


@Composable
private fun NoteItems(notes: List<NoteItem>, onDelete: (NoteItem) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(notes, key = {
            it.id
        }) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.Cyan
                ),
                shape = MaterialTheme.shapes.small
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = it.title ?: "",
                        modifier = Modifier.weight(1f),
                    )
                    Button(
                        onClick = {
                            onDelete(it)
                        }) {
                        Text("Delete")
                    }
                }
            }
        }
    }

}