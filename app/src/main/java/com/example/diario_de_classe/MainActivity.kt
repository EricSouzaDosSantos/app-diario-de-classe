package com.example.diario_de_classe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.diario_de_classe.navigation.AppNavigation
import com.example.diario_de_classe.ui.theme.Diario_de_classeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Diario_de_classeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

//@Composable
//fun StudentCardButton(
//    expanded: Boolean,
//    onClick: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//
//    IconButton(
//        onClick = onClick,
//        modifier = modifier
//    ) {
//        Icon(
//            imageVector = Icons.Filled.ExpandMore,
//            contentDescription = stringResource(R.string.expand_description),
//            tint = MaterialTheme.colorScheme.secondary
//        )
//    }
//
//}
//
//
//@Composable
//fun CardStudent(
//    modifier: Modifier,
//    @DrawableRes img: Int,
//    imgDescription: String,
//    nameStudent: String,
//    nameCourse: String
//) {
//    var expanded by remember { mutableStateOf(false) }
//    Card(
//        modifier = modifier
//            .fillMaxWidth()
//            .padding(16.dp)
//            .animateContentSize(
//                animationSpec = spring(
//                    dampingRatio = Spring.DampingRatioLowBouncy,
//                    stiffness = Spring.StiffnessMediumLow
//                )
//            ),
//        elevation = CardDefaults.cardElevation(0.dp),
//        shape = RoundedCornerShape(bottomStart = 30.dp, topEnd = 30.dp)
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(15.dp),
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.spacedBy(16.dp)
//        ) {
//            Image(
//                modifier = Modifier
//                    .size(100.dp)
//                    .clip(CircleShape)
//                    .background(Color.White),
//                painter = painterResource(img),
//                contentDescription = imgDescription,
//                contentScale = ContentScale.Crop
//            )
//            Column {
//                Text(nameStudent, style = MaterialTheme.typography.displayMedium)
//                Text(nameCourse, style = MaterialTheme.typography.labelSmall)
//            }
//            StudentCardButton(
//                expanded = expanded,
//                onClick = {
//                    expanded = !expanded
//                },
//                modifier = Modifier
//                    .weight(1f)
//                    .wrapContentSize(align = Alignment.CenterEnd)
//            )
//        }
//
//        if (expanded) {
//            MoreInfoStudent()
//        }
//    }
//}
//
//@Composable
//fun TopAppBar(modifier: Modifier = Modifier) {
//    Row(
//        modifier = modifier
//            .fillMaxWidth()
//            .background(MaterialTheme.colorScheme.primary)
//            .padding(16.dp),
//        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.Center
//    ) {
//        Text(
//            text = "Diário de Classe",
//            style = MaterialTheme.typography.displayLarge,
////            color = Color.White
//        )
//    }
//}
//
//
//@Composable
//fun ListOfStudents(
//    modifier: Modifier,
//    studentsList: List<Student>
//) {
//    LazyColumn(modifier = modifier) {
//        items(studentsList) { student ->
//            CardStudent(
//                modifier = Modifier.padding(8.dp),
//                img = student.photo,
//                imgDescription = "Foto do aluno",
//                nameStudent = student.name,
//                nameCourse = student.course
//            )
//        }
//    }
//}
//
//@Composable
//fun MoreInfoStudent() {
//    Column(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(start = 16.dp, bottom = 16.dp),
//        verticalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        Text(
//            text = "Email: aluno@gmail.com",
//            style = MaterialTheme.typography.bodyLarge
//        )
//        Text(
//            text = "Telefone: (00) 0 0000-0000",
//            style = MaterialTheme.typography.bodyLarge
//        )
//        Text(
//            text = "Endereço: Rua dos Alunos, 123 - Cidade, Estado",
//            style = MaterialTheme.typography.bodyLarge
//        )
//    }
//}
//
//@Composable
//@Preview(showSystemUi = true)
//fun PageResult(modifier: Modifier = Modifier) {
//    val layoutDirection = LocalLayoutDirection.current
//    Surface(
//        modifier = Modifier
//            .fillMaxSize()
//            .statusBarsPadding()
//            .padding(
//                start = WindowInsets.safeDrawing.asPaddingValues()
//                    .calculateStartPadding(layoutDirection),
//                end = WindowInsets.safeDrawing.asPaddingValues()
//                    .calculateEndPadding(layoutDirection)
//            )
//    ) {
//
//        ListOfStudents(
//            modifier = modifier,
//            studentsList = DataSource().loadStudents()
//        )
//
//    }
//    //    CardStudent(
////        modifier = Modifier.padding(8.dp),
////        img = R.drawable.outline_person_24,
////        imgDescription = "Foto do aluno",
////        nameStudent = "aluno",
////        nameCourse = "Desenvolvimento de Sistemas"
////    )
//
//}