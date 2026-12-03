package com.example.questapi.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.questapi.R
import com.example.questapi.modeldata.DataSiswa
import com.example.questapi.viewmodel.DetailViewModel
import com.example.questapi.viewmodel.PenyediaViewModel
import com.example.questapi.viewmodel.StatusUIDetail
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailSiswaScreen(
    navigateToEditItem: (Int) -> Unit,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(R.string.detail_siswa),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        }
    ) { innerPadding ->
        DetailBody(
            modifier = modifier.padding(innerPadding),
            viewModel = viewModel,
            onEditClick = navigateToEditItem,
            onDelete = navigateBack
        )
    }
}

@Composable
private fun DetailBody(
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory),
    onEditClick: (Int) -> Unit,
    onDelete: () -> Unit
) {
    val uiState = viewModel.statusUIDetail
    val coroutineScope = rememberCoroutineScope()

    when (uiState) {
        is StatusUIDetail.Loading -> {
            Column(
                modifier = modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(modifier = Modifier.padding(16.dp))
            }
        }

        is StatusUIDetail.Success -> {
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                ItemDetailSiswa(
                    siswa = uiState.satuSiswa,
                    onEditClick = { onEditClick(uiState.satuSiswa.id) },
                    onDelete = {
                        coroutineScope.launch {
                            viewModel.hapusSatuSiswa()
                            onDelete()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        is StatusUIDetail.Error -> {
            Column(
                modifier = modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.gagal),
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
private fun ItemDetailSiswa(
    siswa: DataSiswa,
    onEditClick: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            BarisDetailSiswa(
                label = stringResource(R.string.nama),
                value = siswa.nama
            )

            BarisDetailSiswa(
                label = stringResource(R.string.alamat),
                value = siswa.alamat
            )

            BarisDetailSiswa(
                label = stringResource(R.string.telpon),
                value = siswa.telpon
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onEditClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = stringResource(R.string.update))
                }
                OutlinedButton(
                    onClick = onDelete,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = stringResource(R.string.delete))
                }
            }
        }
    }
}

@Composable
private fun BarisDetailSiswa(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}