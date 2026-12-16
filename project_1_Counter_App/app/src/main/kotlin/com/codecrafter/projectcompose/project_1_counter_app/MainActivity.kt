package com.codecrafter.projectcompose.project_1_counter_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import com.codecrafter.projectcompose.project_1_counter_app.ui.theme.ComposeEmptyActivityTheme

private const val MAX_COUNT = 100

@Composable
fun CounterApp(){

     var count by rememberSaveable{ mutableStateOf(0)}
     var message by rememberSaveable{ mutableStateOf("")}
  Column(
      modifier = Modifier.fillMaxSize().padding(24.dp),
      verticalArrangement = Arrangement.Center,
      horizontalAlignment = Alignment.CenterHorizontally
  ){
    Text(
    text="Counter",
    style= MaterialTheme.typography.headlineMedium
    )
    
    
    Spacer(modifier = Modifier.height(16.dp))
    Card{
      Text(
      text="$count",
      style = MaterialTheme.typography.displayLarge,
      color = MaterialTheme.colorScheme.primary,
      modifier = Modifier.padding(horizontal = 48.dp,vertical = 24.dp)
      )
    }
    Spacer(modifier = Modifier.height(8.dp))
    Text(text=message,
    color = MaterialTheme.colorScheme.error
    )
    Spacer(modifier = Modifier.height(24.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)){
      Button(onClick = {
        if(count > 0){
          count--
          message = ""
        }else{
          message = "Can't Go below 0"
        }
      }){
        Text("-")
      }
      
      OutlinedButton(onClick = {
        count = 0
        message = ""
      }){
        Text("Reset")
      }
      
      Button(onClick = {
        if(count < MAX_COUNT){
          count++
          message = ""
        }else{
          message = "Maximum is $MAX_COUNT"
        }
      }){
        Text("+")
      }
    }
  }
}




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //This is commented only for Get A Best App View
      //  enableEdgeToEdge()
        setContent {
            ComposeEmptyActivityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CounterApp()
                }
            }
        }
    }
}


/*

@Composable
fun CounterApp(){
  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Center,
  horizontalAlignment = Alignment.CenterHorizontally
  ){
    Card{
    Text(
    text="Count : 00",
    style = MaterialTheme.typography.displayLarge,
    modifier = Modifier.padding(horizontal = 48.dp,vertical = 24.dp)
    )
    }
    
    OutlinedButton(onClick = {}){Text("Reset")}
  }
}



*/



/*

@Composable
fun CounterApp(){
  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Center
  ){
    Text(text="Counter : 0",
    style = MaterialTheme.typography.displayLarge,
    color = MaterialTheme.colorScheme.primary
    )
  }
}


*/

/*


@Composable
fun CounterApp(){
  var count by rememberSaveable{mutableStateOf(0)}
  var message by rememberSaveable{mutableStateOf("")}
  
  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Center,
  horizontalAlignment = Alignment.CenterHorizontally
  ){
    Text(text="Counter App",fontSize=56.sp)
    Spacer(modifier = Modifier.height(16.dp))
    Text(text="Count : $count",fontSize=67.sp)
    Text(text=message,fontSize=33.sp)
    Spacer(modifier = Modifier.height(30.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)){
      Button(onClick=
      {
      if(count > 0){
        count--
        message = ""
      }else{
        message = "Can't Go below 0"
      } }){
        Text(text="-",fontSize=25.sp)
      }
      Button(onClick={count = 0}){
        Text(text="Reset",fontSize=25.sp)
      }
      Button(onClick={
           if(count < 100){
             count++
             message = ""
           }else{
             message = "Maximum is 100"
           }
      }){
        Text(text="+",fontSize=25.sp)
      }
    }
  }
}




*/


/*

@Composable
fun CounterApp(){
   var count by rememberSaveable{mutableStateOf(0)}
   
  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Center,
  horizontalAlignment = Alignment.CenterHorizontally
  ){
    Text(text="Counter App",fontSize=56.sp)
    Spacer(modifier = Modifier.height(16.dp))
    Text(text="Count : $count",fontSize=67.sp)
    Spacer(modifier = Modifier.height(30.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)){
      Button(onClick={count--},
      enabled = count > 0){
        Text(text="-",fontSize=25.sp)
      }
      Button(onClick={count = 0}){
        Text(text="Reset",fontSize=25.sp)
      }
      Button(onClick={count = (count + 10).coerceAtMost(100)}){
        Text(text="+",fontSize=25.sp)
      }
    }
  }
}

*/


/*
@Composable
fun CounterApp(){
  var count by rememberSaveable{ mutableStateOf(0) }
  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Center,
  horizontalAlignment = Alignment.CenterHorizontally
  ){
    Text(text="$count",fontSize = 80.sp)
    Button(onClick = {count++}){
      Text(text="+",fontSize=40.sp)
    }
  }
}


*/


/*

@Composable
fun CounterApp(){
  val count = remember{mutableStateOf(0)}
  
  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Center,
  horizontalAlignment = Alignment.CenterHorizontally
  ){
    Text(text="counter : ${count.value}",fontSize=22.sp)
    Button(onClick={count.value = count.value + 1 }){
      Text(text="+",fontSize=35.sp)
    }
  }
}
*/



/*
@Composable
fun CounterApp(){

var count by remember{mutableStateOf(0)}
  Column(
      modifier = Modifier.fillMaxSize(),
      verticalArrangement = Arrangement.Center,
      horizontalAlignment = Alignment.CenterHorizontally
  ){
    Text("Counter App",fontSize=50.sp)
    Spacer(modifier = Modifier.height(30.dp))
    Text("Count : $count",fontSize=15.sp)
    Spacer(modifier = Modifier.height(30.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)){
      Button(onClick={if(count <= 0) count = 0 else count--}){Text(text="-",fontSize=20.sp) }
      
      Button(onClick={count = 0}){Text(text="Reset",fontSize=20.sp) }
      
      Button(onClick={count++}){Text(text="+",fontSize=20.sp) }
    }
  }
}

*/




/*
@Composable
fun CounterApp(){
  var count by remember{mutableStateOf(0)}
  
  
  Column(
      modifier = Modifier.fillMaxSize(),
      verticalArrangement = Arrangement.Center,
      horizontalAlignment = Alignment.CenterHorizontally
  ){
    Text(text ="$count",fontSize=80.sp)
    Spacer(modifier = Modifier.height(16.dp))
    Button(onClick={count++}){
      Text(text="+",fontSize=45.sp)
    }
    
  }
}

*/




/*
@Composable
fun CounterApp(){
  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Center,
  horizontalAlignment = Alignment.CenterHorizontally
  ){
    Text(text="0",fontSize=80.sp)
    Spacer(modifier = Modifier.height(26.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)){
      Button(onClick={}){Text(text="-")}
      Button(onClick={}){Text(text="Reset")}
      Button(onClick={}){Text(text="+")}
    }
  }
}



*/


/*

@Composable
fun CounterApp(){
  Column(
      modifier = Modifier.fillMaxSize(),
      verticalArrangement = Arrangement.Center,
      horizontalAlignment = Alignment.CenterHorizontally
  ){
    var count = 1
    Text(text="Counter : $count",fontSize=50.sp)
    Button(onClick = {count++}){
      Text(text="+",fontSize=30.sp)
    }
  }
}



*/

/*

@Composable
fun CounterApp(){

  val context = LocalContext.current

  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Center,
  horizontalAlignment = Alignment.CenterHorizontally
  ){
    Button(onClick = {
      Toast.makeText(context,"Button Pressed !",Toast.LENGTH_SHORT).show()
    }){
      Text(text="+",fontSize=30.sp)
    }
  }
}



*/


/*
@Composable
fun CounterApp(){
  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Center
  ){
    Button(onClick = {}){
      Text(text = "+",fontSize = 40.sp)
    }
  }
}


*/

/*
@Composable
fun CounterApp(){
  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Top,
  horizontalAlignment = Alignment.CenterHorizontally,
  ){
    Text(text = "0",fontSize = 80.sp)
    Spacer(modifier = Modifier.height(20.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)){
      Text(text="-",fontSize=40.sp)
      Text(text = "Reset", fontSize = 40.sp)
      Text(text ="+", fontSize = 40.sp)
    }
  }
}

*/


/*
@Composable
fun CounterApp(){
  Column(
      modifier = Modifier.fillMaxSize(),
      verticalArrangement = Arrangement.Center,
      horizontalAlignment = Alignment.CenterHorizontally
  ){
    Text(text = "Count App is Builed")
    
    Text(text = "Hello Tell me Any Thing please.",fontSize= 28.sp)
    Spacer(modifier = Modifier.height(16.dp))
    Text("How",fontSize = 80.sp)
  }
}

*/

/*

@Composable
fun CounterApp(){
  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Center,
  horizontalAlignment = Alignment.CenterHorizontally){
    Text("Count App is Builed")
    Text("Hello Tell me Any Thing please.")
    Text("How To Manage")
  }
}


*/



/*
@Composable
fun CounterApp(){
  Column(
  modifier = Modifier.fillMaxSize(),
  verticalArrangement = Arrangement.Center
  ){
    Text("Count App is Builed")
    Text("Hello Tell me Any Thing please.")
    Text("How To Manage")
  }
}
*/

/*
@Composable
fun CounterApp(){
  Column(
    modifier = Modifier.fillMaxSize(),
    horizontalAlignment = Alignment.CenterHorizontally
    // verticalArrangement = Arrangement.Center
  ){
    Text("Count App is Builed")
    Text("Hello Tell me Any Thing please.")
    Text("How To Manage")
  }
}

*/



/*
@Composable
fun CounterApp(){
  Column{
    Text("Counter",fontSize = 23.sp)
    Text("Zero is Best",fontSize = 24.sp)
  }
}

*/

/*
@Composable
fun CounterApp(){
  Text(text = "0")
}

*/

/*
@Composable
fun CounterApp(){
  Text(text ="0",fontSize=40.sp)
}


*/

/*
@Composable
fun CounterApp(){
  val count = 1000
  Text(text="Counter $count",fontSize=46.sp)
}

*/
/*
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Hello $name!"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeEmptyActivityTheme {
        Greeting("Android")
    }
}


*/



