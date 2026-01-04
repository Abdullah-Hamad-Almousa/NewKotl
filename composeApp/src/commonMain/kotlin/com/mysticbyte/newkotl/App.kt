package com.mysticbyte.newkotl

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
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
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App(
    dbFactory: dBfactory
) {

    //noteApp(dbFactory = dbFactory)

    val newkotlDatabase = remember { dbFactory.createDatabase() }
    val notesRepo = remember { NotesRepoImpl(newkotlDatabase.notesDao()) }

    val scope = rememberCoroutineScope()


    var updated by remember { mutableStateOf(false) }


    var notes = remember { mutableStateListOf<NoteItem>() }

    var numCounter by remember { mutableStateOf(0) }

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
            .background(Color(0xFF242424))
    ){

        Column(
            modifier = Modifier
                .padding(17.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ){

            Text(numCounter.toString(),
                modifier = Modifier.padding(7.dp))

            Button(onClick = {
                numCounter++

            },
                modifier = Modifier
                    .padding(13.dp)){
                Text("+1")
            }

        }

    }

}