package com.deckmate.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF071A2B)
private val Blue = Color(0xFF2D8CDB)
private val Background = Color(0xFFF3F6FA)
private val Ink = Color(0xFF13283D)

 data class TrainingTask(val id: String, val category: String, val en: String, val ru: String, val guidance: String)

private val tasks = listOf(
 TrainingTask("A01","Safety","Point out alarms, muster stations, escape routes and reporting channels. Explain how to work safely and the actions to take in an emergency.","Покажи тревожные сигналы, места сбора, пути эвакуации и каналы доклада. Объясни безопасную работу и действия при аварии.","Walk through the vessel with an officer. Identify alarm signals, muster locations, escape routes and reporting methods. Record the date and evidence."),
 TrainingTask("A02","Safety","Use the risk assessment / permit-to-work system. Explain PPE and permit controls for an assigned task.","Используй оценку рисков и систему нарядов-допусков. Объясни СИЗ и меры контроля для назначенной работы.","Review a real risk assessment and permit with the responsible officer. Identify hazards, controls, PPE and stop-work conditions."),
 TrainingTask("A03","Watchkeeping","Assist the officer of the watch (OOW). Maintain a proper lookout, safe speed and security rounds. Explain when to call the Master.","Помогай вахтенному помощнику капитана. Веди наблюдение, соблюдай безопасную скорость и обходы безопасности. Объясни, когда вызывать капитана.","Observe a bridge watch under supervision. Discuss lookout, watch handover, log entries and situations requiring the Master to be called."),
 TrainingTask("A04","Watchkeeping","Report lights, shapes, sounds, bearings, traffic and weather at sea or anchor. Apply COLREGs to a supervised encounter.","Докладывай огни, знаки, звуковые сигналы, пеленги, движение судов и погоду. Применяй МППСС при разборе ситуации.","Practise concise lookout reports and explain the applicable COLREG rule for a traffic situation."),
 TrainingTask("A05","Communication","Use clear maritime English and closed-loop communication. Repeat helm orders and report completion.","Используй понятный морской английский и замкнутый цикл связи. Повторяй команды рулевому и докладывай об исполнении.","Practise standard helm orders, read-back and reporting with the officer. Record phrases and feedback."),
 TrainingTask("A06","Steering","Steer under supervision using gyro and magnetic compass. Compare heading, record deviation and report steering defects.","Управляй судном под наблюдением по гирокомпасу и магнитному компасу. Сравнивай курсы, фиксируй девиацию и докладывай о неисправностях.","Complete supervised steering practice. Record compass headings, compare readings and explain steering changeover procedures."),
 TrainingTask("A07","Steering","Explain or demonstrate supervised steering, follow-up control, alarms and emergency steering drill duties.","Объясни или продемонстрируй управление рулём, follow-up, сигнализацию и обязанности при тренировке аварийного управления.","Identify steering modes and alarms. Explain the bridge-to-steering-gear-room communication and emergency steering checklist."),
 TrainingTask("A08","Navigation","Assist with passage planning. Select and update ENCs, charts and publications. Explain warnings, notices and UKC.","Помогай в планировании перехода. Выбирай и обновляй ENC, карты и пособия. Объясни навигационные предупреждения и UKC.","Review a passage plan with an officer. Identify route appraisal, chart corrections, safety settings, no-go areas and under-keel clearance."),
 TrainingTask("A09","Navigation","Set up ECDIS and demonstrate route check, safety settings, alarms and position monitoring. Refer to the ECDIS familiarisation record.","Настрой ECDIS и покажи проверку маршрута, параметры безопасности, тревоги и контроль места судна. Используй запись ознакомления с ECDIS.","Under supervision, check sensor inputs, safety contour, cross-track limits, alarms and route monitoring. Do not change live settings without permission."),
 TrainingTask("A10","Navigation","Set up radar and ARPA. Use plotting / CPA-TCPA and parallel indexing; explain limitations.","Настрой радар и ARPA. Используй прокладку, CPA/TCPA и параллельную индексацию; объясни ограничения.","Practise radar setup, range selection, tuning, target acquisition, CPA/TCPA assessment and parallel indexing with an officer."),
 TrainingTask("A11","Navigation","Fix and cross-check position by visual bearings, radar and electronic means. Practise dead reckoning and celestial methods when practicable.","Определяй и проверяй место по визуальным пеленгам, радару и электронным средствам. Практикуй счисление и астрономические методы, когда возможно.","Take supervised fixes using available methods. Compare results, identify errors and record the evidence used."),
 TrainingTask("A12","Navigation","Check compass error by transit or celestial observation. Work out a true bearing and report the result.","Определи ошибку компаса по створу или астрономическому наблюдению. Рассчитай истинный пеленг и доложи результат.","Record compass, gyro and true bearings. Show the calculation and explain variation, deviation and compass error."),
 TrainingTask("A13","Navigation","Assist with pre-arrival and departure navigation. Explain turning circle, stopping distance and RPM limits.","Помогай при навигационной подготовке к прибытию и отходу. Объясни циркуляцию, тормозной путь и ограничения RPM.","Review manoeuvring data and bridge checklists. Explain the vessel's turning and stopping characteristics."),
 TrainingTask("A14","Bridge Systems","Explain AIS, VDR, echo sounder, BNWAS, speed log, course recorder and other bridge equipment. Use bridge tests and record faults.","Объясни AIS, VDR, эхолот, BNWAS, лаг, курсограф и другое оборудование мостика. Покажи проверки и регистрацию неисправностей.","Locate equipment, explain purpose and alarms, and identify routine tests and defect-reporting procedures."),
 TrainingTask("A15","Communication","Assist with authority / port / ship communications, including VHF, MF/HF, satcom and GMDSS procedures.","Помогай в связи с властями, портом и судами: VHF, MF/HF, спутниковая связь и процедуры ГМССБ.","Review communication equipment and routine calling procedures. Distinguish distress, urgency and safety communications."),
 TrainingTask("A16","Safety","Identify navigation and deck lights, shapes, sound signals, flags and day shapes. Explain their meaning and applicable rules.","Опознавай навигационные и палубные огни, знаки, звуковые сигналы, флаги и дневные фигуры. Объясни их значение и правила.","Use onboard references to identify signals and explain the relevant COLREG requirements."),
 TrainingTask("A17","Emergency","Take part in a drill. Explain initial response, reporting, personal survival equipment and duties during emergencies.","Участвуй в тренировке. Объясни первичные действия, доклад, индивидуальные спасательные средства и обязанности при аварии.","Review the muster list and participate under supervision. Record the drill, assigned role and lessons learned."),
 TrainingTask("A18","Mooring","Assist with mooring or anchoring briefing. Identify safe positions, line-of-fire hazards, communications and winch checks.","Помогай при инструктаже по швартовке или якорной операции. Определи опасные зоны, line of fire, связь и проверки лебёдок.","Attend a toolbox talk. Identify snap-back zones, PPE, communications, emergency stop and safe working positions."),
 TrainingTask("A19","Deck Operations","Assist with inspecting gangways, pilot ladders, rigging and access barriers. Check the applicable records.","Помогай проверять трапы, лоцманские лестницы, такелаж и ограждения доступа. Проверяй соответствующие записи.","Inspect access equipment with an officer. Check condition, rigging, lighting, securing and required records."),
 TrainingTask("A20","Cargo","Assist with supervised cargo or ballast watch. Read gauges and logs, identify alarms and explain stop-work conditions.","Помогай при контролируемой грузовой или балластной вахте. Считывай приборы и журналы, распознавай тревоги и условия остановки работ.","Review the cargo/ballast plan and monitoring duties. Explain communication, alarm response and emergency shutdown principles."),
 TrainingTask("A21","Cargo","For tankers, trace a cargo line and discuss hazards and ship-shore checks. For other vessels, discuss cargo securing and loading sequence.","Для танкера проследи грузовую линию и обсуди опасности и проверки судно-берег. Для других судов — крепление груза и последовательность погрузки.","Trace the relevant system using approved plans. Identify valves, isolation points, hazards and ship-shore communication checks."),
 TrainingTask("A22","Deck Operations","Identify work through a draft, stability or stress example using vessel data with the responsible officer.","Разбери пример осадки, остойчивости или прочности корпуса с использованием данных судна и под руководством ответственного офицера.","Review an approved example and explain the inputs, limits and why calculations must be checked by the responsible officer."),
 TrainingTask("A23","Maintenance","Assist with PMS checks of life-saving and fire-fighting equipment. Record findings and discuss defects and expiry follow-up.","Помогай в проверках PMS спасательного и противопожарного оборудования. Записывай результаты, дефекты и контроль сроков годности.","Check selected equipment under supervision. Record condition, inspection date, defects and follow-up actions."),
 TrainingTask("A24","Maintenance","Identify and inspect vents, watertight closures, hatches and escape hatches. Discuss checks and restoration after use.","Опознавай и осматривай вентиляцию, водонепроницаемые закрытия, люки и аварийные выходы. Обсуди проверки и восстановление после использования.","Inspect selected closures with an officer. Explain securing, condition checks and reporting of defects."),
 TrainingTask("A25","Maintenance","Assist with checks of anchors, cables, running rigging and cargo gear or deck cranes as fitted.","Помогай проверять якоря, цепи, бегучий такелаж, грузовые устройства или палубные краны при наличии.","Identify components and inspection points. Discuss safe isolation, condition checks and defect reporting."),
 TrainingTask("A26","Maintenance","Inspect coatings and corrosion. Explain paint preparation, equipment and greasing precautions.","Осматривай покрытия и коррозию. Объясни подготовку поверхности, оборудование и меры предосторожности при смазке.","Identify coating damage and corrosion. Discuss surface preparation, PPE, product instructions and safe work practices."),
 TrainingTask("A27","Environment","Explain shipboard controls for garbage, ballast water and sewage. Assist with a relevant record or drill and report abnormal conditions.","Объясни судовые меры контроля мусора, балластных вод и сточных вод. Помоги с записью или тренировкой и докладывай об отклонениях.","Review the applicable shipboard plans and records with an officer. Explain segregation, discharge restrictions and reporting."),
)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState)
  val prefs = getSharedPreferences("deckmate", MODE_PRIVATE)
  setContent { DeckMateApp(prefs) }
 }
}

@Composable fun DeckMateApp(prefs: android.content.SharedPreferences) {
 var tab by remember { mutableStateOf("Home") }
 var selected by remember { mutableStateOf<TrainingTask?>(null) }
 var russian by remember { mutableStateOf(prefs.getBoolean("language_ru",true)) }
 var examTopic by remember { mutableStateOf<String?>(null) }
 var examRunning by remember { mutableStateOf(false) }
 var refresh by remember { mutableIntStateOf(0) }
 val completed = remember(refresh) { tasks.count { prefs.getBoolean("${it.id}_done", false) } }
 MaterialTheme(colorScheme = lightColorScheme(primary=Blue, background=Background, surface=Color.White)) {
  Surface(Modifier.fillMaxSize(), color=Background) {
   Column(Modifier.fillMaxSize().safeDrawingPadding()) {
    if(!examRunning) Row(Modifier.fillMaxWidth().padding(horizontal=12.dp),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.SpaceBetween) {
     Text("DeckMate 0.7.0",fontWeight=FontWeight.Bold,color=Navy)
     TextButton(onClick={russian=!russian;prefs.edit().putBoolean("language_ru",russian).apply()}) { Text(if(russian)"RU / EN" else "EN / RU") }
    }
    if (selected != null) TaskDetail(selected!!, prefs, russian, onBack={selected=null}, onSaved={refresh++})
    else {
     Column(Modifier.weight(1f)) {
      when(tab) {
       "Home" -> Dashboard(completed, onOpenChecklist={tab="Checklist"}, onOpenLearning={tab="Learn"},onOpenPractice={tab="Practice"},russian=russian)
       "Checklist" -> Checklist(prefs, russian, onSelect={selected=it}, refresh=refresh)
       "Learn" -> DeckMateLearning(russian){id->examTopic=id;tab="Test"}
       "Test" -> DeckMateExam(russian,prefs,examTopic){examRunning=it}
       "Practice" -> DeckMatePractice(russian)
       else -> Journal(russian)
      }
     }
     if(!examRunning) NavigationBar(containerColor=Color.White) {
      listOf(Triple("Home",Icons.Default.Home,"Home"),Triple("Checklist",Icons.Default.Checklist,"Tasks"),Triple("Learn",Icons.Default.School,"Learn"),Triple("Test",Icons.Default.Quiz,"Test"),Triple("Journal",Icons.Default.MenuBook,"Journal")).forEach { (key,icon,label) ->
       NavigationBarItem(selected=tab==key,onClick={tab=key;examTopic=null},icon={Icon(icon,null)},label={Text(if(russian)when(key){"Home"->"Главная";"Checklist"->"Задания";"Learn"->"Теория";"Test"->"Тест";else->"Журнал"}else label,fontSize=10.sp)})
      }
     }
    }
   }
  }
 }
}

@Composable private fun Header(title:String, subtitle:String?=null, action:(@Composable ()->Unit)?=null) {
 Column(Modifier.fillMaxWidth().background(Navy).padding(horizontal=20.dp, vertical=20.dp)) {
  Row(verticalAlignment=Alignment.CenterVertically) { Column(Modifier.weight(1f)) { Text(title,color=Color.White,fontSize=24.sp,fontWeight=FontWeight.Bold); if(subtitle!=null) Text(subtitle,color=Color(0xFFB9C9D8),fontSize=12.sp) }; if(action!=null) action() }
 }
}

@Composable private fun Dashboard(done:Int,onOpenChecklist:()->Unit,onOpenLearning:()->Unit,onOpenPractice:()->Unit,russian:Boolean) {
 Column {
  Header("DeckMate","Your onboard training companion")
  Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement=Arrangement.spacedBy(14.dp)) {
   Card(colors=CardDefaults.cardColors(containerColor=Navy),shape=RoundedCornerShape(22.dp)) {
    Column(Modifier.padding(20.dp)) {
     Text("TRAINING PROGRESS",color=Color(0xFFB9C9D8),fontSize=11.sp,fontWeight=FontWeight.Bold)
     Row(verticalAlignment=Alignment.Bottom) { Text("$done",color=Color.White,fontSize=38.sp,fontWeight=FontWeight.Bold); Text(" / 27 tasks",color=Color(0xFFB9C9D8),modifier=Modifier.padding(start=7.dp,bottom=7.dp)) }
     LinearProgressIndicator(progress={done/27f},modifier=Modifier.fillMaxWidth().height(8.dp),color=Color(0xFF56B4F5),trackColor=Color(0xFF29445C))
     Text("${(done*100/27)}% completed",color=Color.White,modifier=Modifier.padding(top=8.dp),fontSize=12.sp)
    }
   }
   Text("Continue your training",fontSize=18.sp,fontWeight=FontWeight.Bold,color=Ink)
   Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) {
    HomeTile("Training checklist","27 practical tasks",Icons.Default.Checklist,Modifier.weight(1f),onOpenChecklist)
    HomeTile("Learning center","Study & practise",Icons.Default.School,Modifier.weight(1f),onOpenLearning)
   }
   HomeTile(if(russian)"Практика" else "Practice",if(russian)"Сценарии · SMCP · компас" else "Scenarios · SMCP · compass",Icons.Default.DirectionsBoat,Modifier.fillMaxWidth(),onOpenPractice)
   Text("Training areas",fontSize=18.sp,fontWeight=FontWeight.Bold,color=Ink)
   listOf("Navigation & bridge","Safety & emergency","Deck and cargo operations","Maintenance & environment").forEachIndexed { i,s ->
    Card(shape=RoundedCornerShape(14.dp),colors=CardDefaults.cardColors(containerColor=Color.White)) { Row(Modifier.fillMaxWidth().padding(14.dp),verticalAlignment=Alignment.CenterVertically) { Icon(listOf(Icons.Default.Explore,Icons.Default.HealthAndSafety,Icons.Default.DirectionsBoat,Icons.Default.Build)[i],null,tint=Blue); Text(s,Modifier.padding(start=12.dp),fontWeight=FontWeight.Medium,color=Ink) } }
   }
  }
 }
}

@Composable private fun HomeTile(title:String,sub:String,icon:androidx.compose.ui.graphics.vector.ImageVector,modifier:Modifier,click:()->Unit) {
 Card(modifier.clickable{click()},shape=RoundedCornerShape(16.dp),colors=CardDefaults.cardColors(containerColor=Color.White)) { Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) { Icon(icon,null,tint=Blue); Text(title,fontWeight=FontWeight.Bold,color=Ink); Text(sub,fontSize=11.sp,color=Color.Gray) } }
}

@Composable private fun Checklist(prefs:android.content.SharedPreferences,russian:Boolean,onSelect:(TrainingTask)->Unit,refresh:Int) {
 val done=tasks.count{prefs.getBoolean("${it.id}_done",false)}
 Column {
  Header("Training checklist","$done of 27 completed")
  LazyColumn(contentPadding=PaddingValues(14.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
   items(tasks) { task ->
    val isDone=prefs.getBoolean("${task.id}_done",false)
    Card(shape=RoundedCornerShape(14.dp),colors=CardDefaults.cardColors(containerColor=Color.White),modifier=Modifier.fillMaxWidth().clickable{onSelect(task)}) {
     Row(Modifier.padding(14.dp),verticalAlignment=Alignment.CenterVertically) {
      Box(Modifier.size(42.dp).background(if(isDone)Color(0xFFE1F4E8) else Color(0xFFE8F2FC),RoundedCornerShape(12.dp)),contentAlignment=Alignment.Center) { Text(task.id,color=if(isDone)Color(0xFF18834A) else Blue,fontWeight=FontWeight.Bold,fontSize=12.sp) }
      Column(Modifier.weight(1f).padding(horizontal=12.dp)) { Text(if(russian)task.ru else task.en,maxLines=2,fontWeight=FontWeight.Medium,color=Ink,fontSize=13.sp); Text(task.category,color=Color.Gray,fontSize=11.sp) }
      Icon(if(isDone)Icons.Default.CheckCircle else Icons.Default.ChevronRight,null,tint=if(isDone)Color(0xFF18834A) else Color.Gray)
     }
    }
   }
  }
 }
}

@Composable private fun TaskDetail(task:TrainingTask,prefs:android.content.SharedPreferences,russian:Boolean,onBack:()->Unit,onSaved:()->Unit) {
 var done by remember(task.id) { mutableStateOf(prefs.getBoolean("${task.id}_done",false)) }
 var status by remember(task.id) { mutableStateOf(prefs.getString("${task.id}_status","Not started") ?: "Not started") }
 var notes by remember(task.id) { mutableStateOf(prefs.getString("${task.id}_notes","") ?: "") }
 Column {
  Header(task.id,"${task.category} • Training task")
  Column(Modifier.fillMaxSize().padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
   Text(if(russian)"Задание" else "Training task",fontWeight=FontWeight.Bold,color=Ink)
   Card(shape=RoundedCornerShape(16.dp),colors=CardDefaults.cardColors(containerColor=Color.White)) { Text(if(russian)task.ru else task.en,Modifier.padding(16.dp),color=Ink,lineHeight=21.sp) }
   Text(if(russian)"Как выполнить" else "Practical guidance",fontWeight=FontWeight.Bold,color=Ink)
   Card(shape=RoundedCornerShape(16.dp),colors=CardDefaults.cardColors(containerColor=Color.White)) { Text(task.guidance,Modifier.padding(16.dp),color=Color(0xFF40566A),fontSize=13.sp,lineHeight=19.sp) }
   Text(if(russian)"Статус" else "Status",fontWeight=FontWeight.Bold,color=Ink)
   Row(horizontalArrangement=Arrangement.spacedBy(7.dp)) {
    listOf("Not started","In progress","Completed").forEach { s -> FilterChip(selected=status==s,onClick={status=s;done=s=="Completed"},label={Text(if(russian) when(s){"Not started"->"Не начато";"In progress"->"В процессе";else->"Выполнено"} else s,fontSize=11.sp)}) }
   }
   Text(if(russian)"Заметки / Evidence" else "Notes / Evidence",fontWeight=FontWeight.Bold,color=Ink)
   OutlinedTextField(notes,{notes=it},modifier=Modifier.fillMaxWidth().heightIn(min=90.dp),placeholder={Text(if(russian)"Что делал, чему научился, что показать офицеру…" else "What you did, what you learned, evidence…")})
   Spacer(Modifier.weight(1f))
   Button(onClick={prefs.edit().putBoolean("${task.id}_done",done).putString("${task.id}_status",status).putString("${task.id}_notes",notes).apply();onSaved();onBack()},modifier=Modifier.fillMaxWidth(),shape=RoundedCornerShape(14.dp)) { Icon(Icons.Default.Save,null); Text(if(russian)"Сохранить" else "Save",Modifier.padding(start=8.dp)) }
   OutlinedButton(onClick=onBack,modifier=Modifier.fillMaxWidth(),shape=RoundedCornerShape(14.dp)) { Text(if(russian)"Назад" else "Back") }
  }
 }
}

internal data class QuizQuestion(val task:String,val category:String,val en:String,val ru:String,val options:List<Pair<String,String>>,val correct:Int,val explanationEn:String,val explanationRu:String)
internal val quizBank = listOf(
 QuizQuestion("A03","Watchkeeping","What is the primary duty of a lookout?","Какова основная обязанность наблюдателя?",listOf("To maintain a proper lookout by sight, hearing and all available means" to "Вести надлежащее наблюдение зрением, слухом и всеми доступными средствами","To steer the vessel at all times" to "Постоянно управлять рулём","To complete the engine-room log" to "Заполнять машинный журнал","To operate the GMDSS console" to "Работать с пультом ГМССБ"),0,"A proper lookout supports a full appraisal of the situation and risk of collision.","Надлежащее наблюдение помогает полностью оценивать обстановку и риск столкновения."),
 QuizQuestion("A04","COLREG","Under the COLREGs, which factor must be assessed to determine risk of collision?","Какой фактор оценивают для определения риска столкновения по МППСС?",listOf("Whether the compass is magnetic" to "Магнитный ли компас","Whether the bearing of an approaching vessel remains appreciably constant" to "Остаётся ли пеленг приближающегося судна практически постоянным","The colour of the vessel's hull" to "Цвет корпуса судна","The vessel's cargo type" to "Тип груза судна"),1,"A steady bearing with decreasing range can indicate collision risk; all circumstances must be considered.","Постоянный пеленг при уменьшении дистанции может указывать на риск столкновения; необходимо учитывать все обстоятельства."),
 QuizQuestion("A06","Steering","What reference direction does a properly operating gyrocompass indicate?","На какое направление указывает исправный гирокомпас?",listOf("Magnetic north" to "Магнитный север","True north" to "Истинный север","Compass north after deviation" to "Компасный север после девиации","The vessel's destination" to "Пункт назначения судна"),1,"A gyrocompass is aligned with the true meridian and indicates true direction, subject to gyro error.","Гирокомпас ориентируется по истинному меридиану и показывает истинное направление с учётом возможной поправки гирокомпаса."),
 QuizQuestion("A06","Steering","What is magnetic deviation?","Что такое девиация магнитного компаса?",listOf("Error caused by the vessel's own magnetic influence" to "Ошибка из-за собственного магнитного влияния судна","The difference between true and magnetic north" to "Разница между истинным и магнитным севером","Error caused only by waves" to "Ошибка, вызванная только волнением","Difference between speed through water and speed over ground" to "Разница между скоростью относительно воды и грунта"),0,"Deviation is the compass error caused by the ship's own magnetic field and nearby magnetic materials.","Девиация — ошибка компаса, вызванная собственным магнитным полем судна и расположенными рядом магнитными материалами."),
 QuizQuestion("A08","Navigation","What is the main purpose of passage planning?","Какова основная цель планирования перехода?",listOf("To prepare a safe berth only" to "Подготовить только безопасное место стоянки","To plan the voyage from berth to berth, considering all relevant risks" to "Спланировать переход от причала до причала с учётом рисков","To calculate fuel consumption only" to "Рассчитать только расход топлива","To replace the Master's standing orders" to "Заменить распоряжения капитана"),1,"Passage planning covers appraisal, planning, execution and monitoring for the whole voyage.","Планирование перехода включает оценку, разработку, выполнение и контроль на всём маршруте."),
 QuizQuestion("A09","ECDIS","What does the safety contour help the OOW identify?","Что помогает определить safety contour в ECDIS?",listOf("The boundary between safe and unsafe water according to the selected settings" to "Границу безопасных и опасных вод согласно выбранным настройкам","The ship's maximum speed" to "Максимальную скорость судна","The magnetic variation" to "Магнитное склонение","The nearest VHF channel" to "Ближайший канал УКВ"),0,"The safety contour is a key ECDIS safety setting; it must be selected and checked using vessel-specific requirements.","Safety contour — важная настройка безопасности ECDIS; её выбирают и проверяют с учётом требований конкретного судна."),
 QuizQuestion("A10","Radar / ARPA","What does CPA represent?","Что означает CPA?",listOf("Course Position Alarm" to "Сигнализация положения курса","Closest Point of Approach" to "Точка наибольшего сближения","Compass Position Adjustment" to "Корректировка положения компаса","Current Pressure Average" to "Среднее текущее давление"),1,"CPA is the predicted closest distance between own ship and a target if present courses and speeds continue.","CPA — прогнозируемое минимальное расстояние между своим судном и целью при сохранении текущих курсов и скоростей."),
 QuizQuestion("A10","Radar / ARPA","What does TCPA indicate?","Что показывает TCPA?",listOf("Time to Closest Point of Approach" to "Время до точки наибольшего сближения","True Course Position Angle" to "Угол истинного курса и положения","Target Compass Performance Alarm" to "Сигнализация работы компаса цели","Time to Change Pilot Area" to "Время до смены лоцманского района"),0,"TCPA is the predicted time remaining until CPA, based on the tracked motion data.","TCPA — прогнозируемое время до CPA на основании данных движения сопровождаемой цели."),
 QuizQuestion("A15","GMDSS","Which priority is used for a grave and imminent danger requiring immediate assistance?","Какой приоритет используется при серьёзной и непосредственной опасности, требующей немедленной помощи?",listOf("Routine" to "Обычный","Safety" to "Безопасность","Distress" to "Бедствие","Administrative" to "Административный"),2,"Distress is used when a ship or person is threatened by grave and imminent danger and requires immediate assistance.","Бедствие используется при серьёзной и непосредственной опасности для судна или человека, когда требуется немедленная помощь."),
 QuizQuestion("A17","Emergency","What should a crew member do when the general emergency alarm sounds?","Что должен сделать член экипажа при сигнале общесудовой тревоги?",listOf("Go to the assigned muster station and follow the muster list" to "Прибыть на назначенное место сбора и действовать по расписанию по тревогам","Wait in the cabin for further news" to "Ждать дальнейших указаний в каюте","Call family ashore" to "Позвонить семье на берег","Stop all communication" to "Прекратить любую связь"),0,"Proceed promptly to the assigned station with required equipment and follow the muster list and orders.","Нужно незамедлительно прибыть на назначенное место с необходимым оснащением и выполнять расписание по тревогам и команды."),
 QuizQuestion("A18","Mooring","What is a snap-back zone?","Что такое snap-back zone?",listOf("A designated safe waiting area" to "Обозначенная безопасная зона ожидания","An area where a parted tensioned mooring line may recoil" to "Зона, куда может отлететь оборвавшийся натянутый швартов","A storage area for ropes" to "Место хранения тросов","A zone used only during anchoring" to "Зона, используемая только при якорной операции"),1,"A parted line under tension can recoil unpredictably; avoid line-of-fire areas and follow the vessel's mooring risk assessment.","Оборвавшийся натянутый швартов может резко и непредсказуемо отлететь; избегай опасной зоны и следуй оценке рисков судна."),
 QuizQuestion("A20","Cargo","What should a cadet do if an abnormal cargo alarm occurs?","Что должен сделать кадет при ненормальном грузовом сигнале тревоги?",listOf("Silence it and continue without reporting" to "Отключить звук и продолжить без доклада","Inform the responsible officer immediately and follow ship procedures" to "Немедленно доложить ответственному офицеру и действовать по судовым процедурам","Change cargo settings independently" to "Самостоятельно изменить настройки грузовой системы","Ignore it if the operation appears normal" to "Игнорировать, если операция кажется нормальной"),1,"Report alarms promptly; do not alter cargo controls unless authorised and trained.","О тревогах нужно немедленно докладывать; нельзя менять настройки грузовой системы без полномочий и подготовки."),

 QuizQuestion("A01","Safety","Where should a crew member report after the general alarm?","Куда должен прибыть член экипажа после общесудовой тревоги?",listOf("Assigned muster station" to "На назначенное место сбора","Bridge wing" to "На крыло мостика","Any open deck" to "На любую открытую палубу","Cargo control room in every case" to "Всегда в грузовую диспетчерскую"),0,"Follow the muster list and vessel emergency instructions.","Следуй расписанию по тревогам и судовым аварийным инструкциям."),
 QuizQuestion("A02","Safety","What is the purpose of a risk assessment?","Для чего проводится оценка рисков?",listOf("Identify hazards and define controls" to "Выявить опасности и определить меры контроля","Replace supervision" to "Заменить надзор","Guarantee zero risk" to "Гарантировать нулевой риск","Record only the job title" to "Записать только название работы"),0,"Risk assessment identifies hazards, evaluates risk and establishes controls before work.","Оценка рисков выявляет опасности, оценивает риск и устанавливает меры контроля до начала работы."),
 QuizQuestion("A05","Communication","What is closed-loop communication?","Что такое связь с подтверждением команды?",listOf("Receive, repeat back, perform and report completion" to "Принять, повторить, выполнить и доложить","Give an order without confirmation" to "Отдать команду без подтверждения","Use hand signals only" to "Использовать только жесты","Avoid reporting routine actions" to "Не докладывать о действиях"),0,"Read-back helps confirm that an instruction was correctly understood.","Повтор команды помогает убедиться, что указание правильно понято."),
 QuizQuestion("A07","Steering","What should be done if steering control fails?","Что делать при отказе управления рулём?",listOf("Immediately inform the OOW and follow emergency steering procedure" to "Немедленно доложить вахтенному помощнику и действовать по процедуре аварийного управления","Keep course without reporting" to "Продолжать курс без доклада","Attempt repairs alone" to "Самостоятельно ремонтировать систему","Disable all alarms" to "Отключить все тревоги"),0,"Raise the alarm/report promptly and follow the vessel's emergency steering checklist.","Немедленно сообщи об отказе и следуй судовому чек-листу аварийного управления."),
 QuizQuestion("A11","Navigation","Why should a position fix be cross-checked?","Зачем проверять место судна независимым способом?",listOf("To detect errors and confirm reliability" to "Чтобы выявить ошибки и подтвердить достоверность","To avoid keeping a log" to "Чтобы не вести журнал","To replace visual lookout" to "Чтобы заменить визуальное наблюдение","To increase chart scale" to "Чтобы увеличить масштаб карты"),0,"Independent methods can reveal sensor, plotting or identification errors.","Независимые методы помогают выявить ошибки датчиков, прокладки или опознания ориентиров."),
 QuizQuestion("A12","Navigation","What is variation?","Что такое магнитное склонение?",listOf("Angle between true and magnetic north" to "Угол между истинным и магнитным севером","Ship-induced compass error" to "Ошибка компаса от магнитного поля судна","Gyro settling time" to "Время установления гирокомпаса","Difference between heading and course over ground" to "Разница между курсом и путевым углом"),0,"Variation is the angular difference between true and magnetic meridians at a location.","Склонение — угловая разница между истинным и магнитным меридианами в данном месте."),
 QuizQuestion("A13","Navigation","Where should manoeuvring characteristics be checked?","Где проверять маневренные характеристики судна?",listOf("Approved manoeuvring booklet / wheelhouse poster and Master's guidance" to "В одобренном маневренном буклете / на плакате мостика и по указаниям капитана","Only by estimating" to "Только приблизительно","In the crew list" to "В списке экипажа","In the garbage record book" to "В журнале мусора"),0,"Use vessel-specific approved data; actual response varies with loading and conditions.","Используй одобренные данные конкретного судна; фактическая реакция зависит от загрузки и условий."),
 QuizQuestion("A14","Bridge Systems","What should you do if bridge equipment shows a fault?","Что делать при неисправности оборудования мостика?",listOf("Report it promptly and follow defect procedures" to "Незамедлительно доложить и действовать по процедуре регистрации неисправностей","Hide the alarm" to "Скрыть тревогу","Disconnect it without permission" to "Отключить без разрешения","Assume the backup is working" to "Предположить, что резерв исправен"),0,"Report the fault and verify backup arrangements with the responsible officer.","Доложи о неисправности и проверь резервные средства с ответственным офицером."),
 QuizQuestion("A16","COLREG","What is the purpose of navigation lights?","Для чего нужны навигационные огни?",listOf("Indicate vessel status, aspect and activity as prescribed" to "Показывать статус, ракурс и деятельность судна по правилам","Illuminate the whole sea" to "Освещать всё море","Show cargo type" to "Показывать тип груза","Replace sound signals" to "Заменять звуковые сигналы"),0,"Lights and shapes communicate prescribed information under the COLREGs.","Огни и фигуры передают предусмотренную МППСС информацию."),
 QuizQuestion("A19","Deck Operations","What is essential before using a pilot ladder?","Что важно проверить перед использованием лоцманской лестницы?",listOf("Condition, rigging, securing and required safety arrangements" to "Состояние, правильность установки, крепление и необходимые меры безопасности","Paint colour only" to "Только цвет окраски","Whether it is stored nearby" to "Только наличие поблизости","Nothing if the pilot is waiting" to "Ничего, если лоцман уже ожидает"),0,"Inspect and rig access equipment according to applicable requirements and vessel procedures.","Осматривай и устанавливай средство доступа по применимым требованиям и судовым процедурам."),
 QuizQuestion("A21","Cargo","Before tracing a cargo line, which source should be used?","Чем пользоваться перед прослеживанием грузовой линии?",listOf("Approved vessel piping plan and officer's instruction" to "Одобренной схемой трубопроводов судна и указаниями офицера","Memory alone" to "Только памятью","A random valve label" to "Случайной маркировкой клапана","An internet diagram for another ship" to "Интернет-схемой другого судна"),0,"Use the ship's current approved plans and verify the system with the responsible officer.","Используй актуальные одобренные схемы судна и проверяй систему с ответственным офицером."),
 QuizQuestion("A22","Stability","Why must stability calculations use vessel-specific data?","Почему расчёты остойчивости должны использовать данные конкретного судна?",listOf("Because limits and hydrostatic data are vessel-specific" to "Потому что ограничения и гидростатические данные относятся к конкретному судну","Because all ships have identical stability" to "Потому что у всех судов одинаковая остойчивость","To avoid checking results" to "Чтобы не проверять результаты","Because draft is irrelevant" to "Потому что осадка не имеет значения"),0,"Use approved stability information and have calculations checked by the responsible officer.","Используй одобренную информацию по остойчивости; расчёты должен проверить ответственный офицер."),
 QuizQuestion("A23","Maintenance","What should be done when a defect is found during an equipment check?","Что делать при обнаружении дефекта во время проверки оборудования?",listOf("Record and report it for follow-up" to "Зафиксировать и доложить для дальнейших действий","Ignore it if equipment looks usable" to "Игнорировать, если оборудование выглядит пригодным","Change the inspection date" to "Изменить дату проверки","Remove the item from the inventory" to "Удалить предмет из описи"),0,"Follow PMS and vessel defect-reporting procedures; do not certify equipment yourself.","Следуй PMS и судовой процедуре доклада о дефектах; не подтверждай исправность самостоятельно."),
 QuizQuestion("A24","Maintenance","Why must watertight doors and hatches be restored after use?","Почему после использования нужно закрывать водонепроницаемые двери и люки?",listOf("To maintain the vessel's required watertight integrity" to "Чтобы сохранять требуемую водонепроницаемость судна","To reduce lighting" to "Чтобы уменьшить освещение","To prevent noise only" to "Только чтобы уменьшить шум","To improve radio reception" to "Чтобы улучшить радиоприём"),0,"Closures must be operated and secured as required by the vessel's procedures.","Закрытия должны использоваться и фиксироваться согласно судовым процедурам."),
 QuizQuestion("A25","Maintenance","What is the safe approach to inspecting deck machinery?","Как безопасно осматривать палубные механизмы?",listOf("Follow isolation, permit and supervision requirements" to "Соблюдать требования изоляции, наряда-допуска и надзора","Inspect moving parts by hand" to "Проверять движущиеся части рукой","Remove guards while running" to "Снимать ограждения во время работы","Work without informing the operator" to "Работать, не предупредив оператора"),0,"Use the ship's risk assessment and isolation procedures before inspection or maintenance.","Перед осмотром или обслуживанием соблюдай судовую оценку рисков и процедуры изоляции."),
 QuizQuestion("A26","Maintenance","What is the first consideration before using a coating product?","Что прежде всего нужно сделать перед применением лакокрасочного материала?",listOf("Read product instructions and safety data; select required PPE" to "Изучить инструкцию и паспорт безопасности; выбрать необходимые СИЗ","Mix products by guesswork" to "Смешивать материалы наугад","Work without ventilation" to "Работать без вентиляции","Ignore ignition hazards" to "Игнорировать источники воспламенения"),0,"Follow the product safety data, ventilation and fire precautions and vessel procedures.","Соблюдай паспорт безопасности, требования вентиляции, пожарной безопасности и судовые процедуры."),
 QuizQuestion("A27","Environment","How should garbage be handled onboard?","Как обращаться с мусором на судне?",listOf("Segregate, record and dispose of it under the ship garbage plan and applicable rules" to "Разделять, учитывать и сдавать по судовому плану мусора и применимым правилам","Discharge it whenever convenient" to "Сбрасывать при первой возможности","Mix all categories" to "Смешивать все категории","Burn it without authorisation" to "Сжигать без разрешения"),0,"Follow the Garbage Management Plan, placards and discharge restrictions; ask the officer if unsure.","Следуй плану управления мусором, плакатам и ограничениям сброса; при сомнениях спроси офицера.")
)

@Composable private fun Journal(russian:Boolean) {
 Column { Header(if(russian)"Морской журнал" else "Sea journal","Your practical learning record")
  Column(Modifier.fillMaxSize().padding(20.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
   Icon(Icons.Default.EditNote,null,tint=Blue,modifier=Modifier.size(42.dp))
   Text(if(russian)"Журнал практики" else "Practice journal",fontWeight=FontWeight.Bold,fontSize=20.sp,color=Ink)
   Text(if(russian)"В этой версии записи к каждому заданию сохраняются в разделе Training Checklist. Отдельный журнал с датами, часами практики и вложениями будет добавлен следующим этапом." else "In this version, notes are saved inside each Training Checklist task. A dedicated journal with dates, practice hours and attachments is planned for the next iteration.",color=Color.Gray,lineHeight=21.sp)
  }
 }
}
