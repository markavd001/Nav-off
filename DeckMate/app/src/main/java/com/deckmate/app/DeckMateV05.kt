package com.deckmate.app
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
private val PNav=Color(0xFF071A2B)
@Composable fun DeckMatePractice(russian:Boolean) {
 var page by remember { mutableIntStateOf(0) }
 Column(Modifier.fillMaxSize().background(Color(0xFFF1F5F9))) {
  Column(Modifier.fillMaxWidth().background(PNav).padding(18.dp)) {
   Text(if(russian) "ПРАКТИКА" else "PRACTICE",color=Color.Cyan,fontSize=11.sp)
   Text(if(russian) "Тренажёр палубной команды" else "Deck operations trainer",color=Color.White,fontSize=22.sp,fontWeight=FontWeight.Bold)
  }
  TabRow(selectedTabIndex=page) { listOf(if(russian)"Сценарии" else "Scenarios","SMCP",if(russian)"Компас" else "Compass").forEachIndexed { i,s -> Tab(page==i,{page=i},text={Text(s)}) } }
  when(page) { 0 -> PScenarios(russian); 1 -> PPhrases(russian); else -> PCompass(russian) }
 }
}
private data class PScenario(val title:String,val situation:String,val answer:String)
@Composable private fun PScenarios(ru:Boolean) {
 val data=listOf(
 PScenario("Вахта / Bridge watch","На радаре цель, CPA уменьшается.","Сохраняй наблюдение, проверь визуальные и радарные данные, CPA/TCPA, оцени ситуацию по МППСС. Докладывай OOW/капитану по standing orders. Не полагайся только на AIS."),
 PScenario("Швартовка / Mooring","Швартовный конец под нагрузкой, рядом люди.","Предупреди людей, держись вне bight и snap-back зон. При опасности останови работу и доложи ответственному офицеру. Не трогай нагруженный конец."),
 PScenario("Замкнутое пространство / Enclosed space","Просят зайти в танк без наряда и замера атмосферы.","Не входи. Нужны разрешение, изоляция, газоанализ, вентиляция, наблюдающий, связь и готовность спасения по процедуре судна. Не предпринимай самовольное спасение."),
 PScenario("Грузовая вахта / Cargo watch","Во время грузовых операций неожиданно меняется давление.","Немедленно сообщи ответственному офицеру, следуй cargo plan и ship/shore checklist. Не переключай клапаны самостоятельно; остановка/ESD — только по процедуре и команде."),
 PScenario("Человек за бортом / MOB","Ты увидел падение человека за борт.","Громко объяви Man overboard, подними тревогу, непрерывно указывай на человека, брось спасательный круг если доступен и сообщи на мостик.")
 )
 var opened by remember { mutableIntStateOf(-1) }
 LazyColumn(Modifier.fillMaxSize().padding(12.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
  items(data) { d -> Card { Column(Modifier.fillMaxWidth().padding(14.dp)) {
   Text(d.title,fontWeight=FontWeight.Bold,color=PNav); Text(d.situation,Modifier.padding(top=6.dp))
   TextButton(onClick={opened=if(opened==data.indexOf(d))-1 else data.indexOf(d)}) { Text(if(opened==data.indexOf(d)) if(ru)"Скрыть" else "Hide" else if(ru)"Разбор" else "Debrief") }
   if(opened==data.indexOf(d)) Text(d.answer,color=Color(0xFF245C85),modifier=Modifier.padding(top=4.dp))
  } } }
  item { Text(if(ru)"Учебный материал. Следуй SMS судна, muster list и командам капитана." else "Training only. Follow vessel SMS, muster list and Master's orders.",fontSize=11.sp) }
 }
}
@Composable private fun PPhrases(ru:Boolean) {
 val phrases=listOf("Stand by on VHF channel …" to "Будьте на связи на УКВ канале …","Report your position." to "Доложите местоположение.","Say again, please." to "Повторите, пожалуйста.","I require assistance." to "Мне требуется помощь.","Keep clear of the mooring lines." to "Держитесь подальше от швартовных концов.","Stop cargo operations." to "Остановить грузовые операции.","The vessel is not under command." to "Судно лишено возможности управляться.","I will call the Master." to "Я вызову капитана.","Steady on course …" to "Следовать курсом …")
 var translate by remember { mutableStateOf(true) }
 LazyColumn(Modifier.fillMaxSize().padding(12.dp),verticalArrangement=Arrangement.spacedBy(7.dp)) {
  item { Row { Text(if(ru)"Морской английский / SMCP" else "Maritime English / SMCP",Modifier.weight(1f),fontWeight=FontWeight.Bold); Switch(translate,{translate=it}) } }
  items(phrases) { (en,local) -> Card { Column(Modifier.padding(14.dp)) { Text(en,fontWeight=FontWeight.SemiBold); if(translate) Text(local,color=Color.Gray) } } }
 }
}
@Composable private fun PCompass(ru:Boolean) {
 var cc by remember { mutableStateOf("120") }; var dev by remember { mutableStateOf("3") }; var variation by remember { mutableStateOf("7") }; var answer by remember { mutableStateOf<Double?>(null) }
 Column(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
  Text(if(ru)"Компасный → истинный курс" else "Compass → true course",fontWeight=FontWeight.Bold,fontSize=18.sp,color=PNav)
  Text(if(ru)"Восток: +, запад: −. ИК = КК + девиация + склонение." else "East: +, west: −. True = Compass + deviation + variation.")
  OutlinedTextField(cc,{cc=it;answer=null},label={Text(if(ru)"Компасный курс °" else "Compass course °")},singleLine=true)
  OutlinedTextField(dev,{dev=it;answer=null},label={Text(if(ru)"Девиация °" else "Deviation °")},singleLine=true)
  OutlinedTextField(variation,{variation=it;answer=null},label={Text(if(ru)"Склонение °" else "Variation °")},singleLine=true)
  Button(onClick={val c=cc.toDoubleOrNull();val d=dev.toDoubleOrNull();val v=variation.toDoubleOrNull();answer=if(c!=null&&d!=null&&v!=null)((c+d+v)%360+360)%360 else null},modifier=Modifier.fillMaxWidth()){Text(if(ru)"Рассчитать" else "Calculate")}
  answer?.let { Text("%.1f°".format(it),fontSize=30.sp,fontWeight=FontWeight.Bold,color=PNav) }
  Text(if(ru)"Проверь знаки поправок и судовые данные. Реальные расчёты сверяй с офицером." else "Verify correction signs and vessel data with the responsible officer.",fontSize=11.sp)
 }
}
