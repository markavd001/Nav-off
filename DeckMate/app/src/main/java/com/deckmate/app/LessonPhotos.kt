package com.deckmate.app

import android.graphics.BitmapFactory
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.json.JSONObject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private val labels = """
Экипаж на месте сбора|Crew at the muster station
Спасательные жилеты на воде|Lifejackets in use
Защита глаз и слуха|Eye and hearing protection
Переносной газоанализатор|Portable gas detector
Команда мостика на вахте|Bridge watch team
Судовой якорь|Ship’s anchor
Наблюдение в бинокль|Lookout using binoculars
Парусное судно в тумане|Sailing vessel in fog
Судовая УКВ-радиостанция|Marine VHF radio
Машинный телеграф для передачи команд|Engine order telegraph
Репитер гирокомпаса|Gyrocompass repeater
Магнитный компас в нактоузе|Magnetic compass in a binnacle
Пульт рулевого управления|Steering control console
Проверка давления в рулевой машине|Steering gear pressure check
Морская навигационная карта|Nautical chart
Параллельная линейка для прокладки|Parallel ruler for chartwork
Работа с электронным картографическим дисплеем|Using an electronic chart display
Пример электронной карты|Electronic chart example
Монитор судового радара|Marine radar monitor
Антенна судового радара|Marine radar antenna
Наблюдения с секстаном|Sextant observations
Судовой приёмник GPS ранней модели|Early marine GPS receiver
Картушка с направлениями в градусах|Compass rose graduated in degrees
Измерение азимута на судне|Taking an azimuth aboard ship
Буксир у борта контейнеровоза|Tug alongside a container ship
Управление ходом с мостика|Engine controls on the bridge
Эхолот для измерения глубины|Echo sounder for depth measurement
Судовая система АИС|Shipboard AIS
Консоль ГМССБ|GMDSS radio console
Аварийный радиобуй EPIRB|Emergency position-indicating radio beacon
Панель управления навигационными огнями|Navigation lights control panel
Подъём дневного знака|Hoisting a day shape
Судовая пожарная тренировка|Shipboard fire drill
Спасательный круг на борту|Lifebuoy on board
Швартовная лебёдка на торговом судне|Mooring winch on a merchant ship
Работа со швартовными концами|Handling mooring lines
Установка лоцманского трапа|Pilot ladder arrangement
Судовой сходной трап|Ship’s gangway
Управление грузовыми системами танкера|Tanker cargo control station
Схема расположения дифферентных танков|Trim tank arrangement diagram
Танкер у нефтяного причала|Tanker alongside an oil jetty
Грузовые трубопроводы на палубе|Cargo piping on deck
Марки осадки у носа судна|Bow draft marks
Грузовая марка на борту|Load line on the hull
Контейнеры спасательных плотов|Liferaft containers
Судовой пожарный рукав|Shipboard fire hose
Водонепроницаемая дверь и задрайки|Watertight door and dogs
Палубный груз на люковых крышках|Deck cargo on hatch covers
Якорное устройство контейнеровоза|Container ship anchor handling equipment
Палубный кран|Deck crane
Следы коррозии на судовой конструкции|Corrosion on a ship structure
Корпус буксира в сухом доке|Tugboat hull in dry dock
Раздельный сбор отходов|Waste segregation
Откачка балластной воды|Pumping out ballast water
""".trim().lines()

@Composable private fun Photograph(n:Int, label:String, large:Boolean, modifier:Modifier) {
 val assets=LocalContext.current.assets
 val bitmap by produceState<ImageBitmap?>(null,n,large) {
  value=withContext(Dispatchers.IO) {
   assets.open("lessons/p"+n.toString().padStart(2,'0')+".jpg").use {
    BitmapFactory.decodeStream(it,null,BitmapFactory.Options().apply { inSampleSize=if(large)1 else 2 })?.asImageBitmap()
   }
  }
 }
 bitmap?.let { Image(it,label,modifier,contentScale=ContentScale.Fit) } ?: Box(modifier,contentAlignment=Alignment.Center){CircularProgressIndicator()}
}

@Composable internal fun LessonPhotos(id:String,ru:Boolean) {
 val start=(id.drop(1).toInt()-1)*2
 var selected by remember(id){mutableIntStateOf(-1)}
 fun name(n:Int)=labels[n].split('|')[if(ru)0 else 1]
 Row(Modifier.fillMaxWidth().padding(bottom=12.dp),horizontalArrangement=Arrangement.spacedBy(8.dp)){
  for(n in start..start+1) {
   Column(Modifier.weight(1f).clip(RoundedCornerShape(10.dp)).background(Color.White).clickable{selected=n}){
    Photograph(n,name(n),false,Modifier.fillMaxWidth().aspectRatio(1.4f).background(Color(0xff102539)))
    Text(name(n),Modifier.padding(8.dp),style=MaterialTheme.typography.bodySmall,color=Color(0xff102539))
   }
  }
 }
 val n=selected
 if(n<0)return
 val assets=LocalContext.current.assets
 val credit=remember(n){assets.open("lessons/credits.json").bufferedReader().use{JSONObject(it.readText()).getJSONArray(n.toString())}}
 var details by remember(n){mutableStateOf(false)}
 Dialog(onDismissRequest={selected=-1},properties=DialogProperties(usePlatformDefaultWidth=false)){
  Column(Modifier.fillMaxSize().background(Color(0xff071a2b)).safeDrawingPadding().padding(12.dp)){
   Row(verticalAlignment=Alignment.CenterVertically){
    Text("$id · "+name(n),Modifier.weight(1f),color=Color.White)
    TextButton(onClick={selected=-1}){Text(if(ru)"Закрыть" else "Close",color=Color.Cyan)}
   }
   if(details) Column(Modifier.weight(1f).verticalScroll(rememberScrollState())){
    Text((0..4).map{credit.optString(it)}.filter{it.isNotBlank()}.joinToString("\n\n"),color=Color.White)
    Text(if(ru)"Wikimedia Commons · размер изменён, JPEG" else "Wikimedia Commons · resized, JPEG",color=Color.LightGray)
   } else key(n) {
    var scale by remember{mutableFloatStateOf(1f)}
    var pan by remember{mutableStateOf(Offset.Zero)}
    BoxWithConstraints(Modifier.weight(1f).fillMaxWidth().clip(RoundedCornerShape(6.dp))){
     val w=constraints.maxWidth.toFloat()
     val h=constraints.maxHeight.toFloat()
     val gesture=rememberTransformableState{factor,delta,_->
      scale=(scale*factor).coerceIn(1f,5f)
      val x=w*(scale-1)/2
      val y=h*(scale-1)/2
      pan=Offset((pan.x+delta.x).coerceIn(-x,x),(pan.y+delta.y).coerceIn(-y,y))
     }
     Photograph(n,name(n),true,Modifier.fillMaxSize().transformable(gesture).graphicsLayer{scaleX=scale;scaleY=scale;translationX=pan.x;translationY=pan.y})
    }
    Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.Center){
     TextButton(onClick={scale=1f;pan=Offset.Zero}){Text("1×",color=Color.White)}
     TextButton(onClick={scale=(scale+1f).coerceAtMost(5f)}){Text("+",color=Color.Cyan)}
    }
   }
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
    TextButton(onClick={selected=if(n==start)start+1 else start}){Text(if(n==start)"2 / 2 →" else "← 1 / 2",color=Color.White)}
    TextButton(onClick={details=!details}){Text(if(details){if(ru)"К фото" else "Photo"}else if(ru)"Источник" else "Source",color=Color.Cyan)}
   }
  }
 }
}
