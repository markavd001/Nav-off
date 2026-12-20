package com.deckmate.app

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import android.content.SharedPreferences
import android.os.SystemClock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

internal data class ExamQ(val topic:String,val ru:String,val en:String,val optsRu:List<String>,val optsEn:List<String>,val correct:Int,val explainRu:String,val explainEn:String)
internal val examBank = listOf(
ExamQ("A01","Что нужно сделать после сигнала общей тревоги?","What should you do after the general alarm?",listOf("Идти на место сбора по muster list","Остаться в каюте","Самостоятельно покинуть судно","Позвонить домой"),listOf("Proceed to muster station as listed","Stay in cabin","Abandon ship on your own","Call home"),0,"Следуй muster list, надень назначенное СИЗ и доложи на месте сбора.","Follow the muster list, wear assigned PPE and report to your station."),
ExamQ("A02","Можно ли начинать работу без оценки риска и инструктажа?","May work start without risk assessment and briefing?",listOf("Да, если работа короткая","Нет, сначала нужны требуемые проверки и инструктаж","Только ночью","Если рядом коллега"),listOf("Yes, if brief","No, required checks and briefing come first","Only at night","If a colleague is nearby"),1,"Работа начинается только после выполнения требований SMS и разрешений.","Work starts only after SMS and permit requirements are met."),
ExamQ("A03","Что делать при обнаружении опасности во время вахты?","What should you do if you notice danger on watch?",listOf("Игнорировать","Немедленно доложить OOW","Ждать смены","Изменить курс самостоятельно"),listOf("Ignore it","Report immediately to OOW","Wait for relief","Alter course yourself"),1,"Немедленный доклад позволяет вахтенному офицеру оценить ситуацию.","Immediate reporting lets the OOW assess the situation."),
ExamQ("A04","На что нельзя полагаться как на единственный источник наблюдения?","Which must not be the sole source of lookout?",listOf("Визуальное наблюдение","Радар","AIS","Слуховое наблюдение"),listOf("Visual lookout","Radar","AIS","Sound lookout"),2,"AIS может быть неполным или ошибочным; используй все доступные средства.","AIS may be incomplete or wrong; use all available means."),
ExamQ("A05","Что делать, если команда по радио непонятна?","What if a radio instruction is unclear?",listOf("Угадать смысл","Запросить повтор и подтверждение","Молчать","Передать случайную команду"),listOf("Guess","Request repetition and clarification","Stay silent","Relay a random order"),1,"Критичные команды должны быть поняты и подтверждены.","Critical instructions must be understood and acknowledged."),
ExamQ("A06","Что делать при неисправности рулевого управления?","What should you do if steering fails?",listOf("Скрыть неисправность","Немедленно доложить на мостик","Переключить режим без команды","Покинуть пост"),listOf("Hide the failure","Report to the bridge immediately","Change mode without order","Leave the station"),1,"Доложи мосту и действуй по команде и процедуре.","Report to the bridge and follow orders and procedures."),
ExamQ("A07","Кто разрешает переход на аварийное рулевое управление?","Who authorizes change to emergency steering?",listOf("Любой матрос","Ответственный офицер/мостик по процедуре","Портовый агент","Никто"),listOf("Any rating","Responsible officer/bridge under procedure","Port agent","Nobody"),1,"Переключение выполняется по судовой процедуре и команде.","Changeover follows vessel procedure and instructions."),
ExamQ("A08","Что должен сделать матрос при замеченном отклонении от маршрута?","What should a rating do if route deviation is noticed?",listOf("Сообщить OOW","Самостоятельно перепланировать маршрут","Отключить ECDIS","Ничего"),listOf("Inform the OOW","Replan route independently","Switch off ECDIS","Do nothing"),0,"Отклонение немедленно докладывается вахтенному офицеру.","Report route deviation to the OOW immediately."),
ExamQ("A09","Что важно проверить на ECDIS перед использованием?","What is important to check on ECDIS?",listOf("Только яркость","Масштаб, safety settings, маршрут и тревоги","Только название судна","Цвет фона"),listOf("Brightness only","Scale, safety settings, route and alarms","Ship name only","Background colour"),1,"Настройки безопасности и актуальность карты критичны.","Safety settings and chart currency are critical."),
ExamQ("A10","Что означает CPA?","What does CPA mean?",listOf("Ближайшая точка сближения","Скорость судна","Осадка","Поправка компаса"),listOf("Closest point of approach","Ship speed","Draft","Compass correction"),0,"CPA — ожидаемое минимальное расстояние сближения.","CPA is the predicted closest distance between vessels."),
ExamQ("A11","Что делать при расхождении данных GNSS и визуального наблюдения?","What if GNSS and visual fixes disagree?",listOf("Игнорировать визуальные данные","Немедленно доложить OOW и перепроверить","Выключить все приборы","Изменить маршрут"),listOf("Ignore visual data","Report to OOW and cross-check","Switch off all equipment","Change route"),1,"Расхождение требует проверки независимыми методами.","Disagreement requires independent cross-checking."),
ExamQ("A12","Как применять девиацию и склонение?","How should deviation and variation be applied?",listOf("По памяти без знаков","По судовым данным и принятой системе знаков","Всегда вычитать","Всегда прибавлять"),listOf("From memory without signs","Using vessel data and correct sign convention","Always subtract","Always add"),1,"Знак поправки зависит от восточного/западного значения.","Correction sign depends on east/west values."),
ExamQ("A13","Где опасно находиться при швартовке?","Where is it dangerous to stand during mooring?",listOf("В snap-back зоне и внутри bight","На безопасном посту","Вне линии концов","В месте сбора"),listOf("In snap-back zone or bight","At safe station","Clear of lines","At muster station"),0,"Нагруженный конец может резко отдать энергию при обрыве.","A loaded line can release energy violently if it parts."),
ExamQ("A14","Что делать при тревоге навигационного оборудования?","What should you do when navigation equipment alarms?",listOf("Сразу сбросить","Выяснить причину и доложить OOW","Отключить питание","Игнорировать"),listOf("Reset immediately","Identify cause and inform OOW","Cut power","Ignore it"),1,"Не сбрасывай тревогу без выяснения причины.","Do not silence an alarm without identifying its cause."),
ExamQ("A15","Кто отвечает за радиообмен GMDSS?","Who is responsible for GMDSS radio operation?",listOf("Любой посетитель","Назначенный квалифицированный оператор","Повар","Агент"),listOf("Any visitor","Designated qualified operator","Cook","Agent"),1,"Радиооперации выполняются назначенным компетентным персоналом.","Radio operations are handled by designated competent personnel."),
ExamQ("A16","Для чего нужны навигационные огни?","What are navigation lights for?",listOf("Для украшения","Для определения положения и статуса судна","Для освещения кают","Для связи с портом"),listOf("Decoration","To indicate vessel aspect and status","Cabin lighting","Port communication"),1,"Огни помогают определить статус судна ночью и в условиях ограниченной видимости.","Lights show vessel aspect and status at night or in restricted visibility."),
ExamQ("A17","Что делать при обнаружении пожара?","What should you do on discovering fire?",listOf("Поднять тревогу и сообщить мосту","Спрятаться","Открыть все двери","Самостоятельно войти в дым"),listOf("Raise alarm and inform bridge","Hide","Open all doors","Enter smoke alone"),0,"Подними тревогу, сообщи место и действуй по muster list.","Raise the alarm, report location and follow the muster list."),
ExamQ("A18","Где нельзя стоять при работе со швартовами?","Where must you not stand during mooring?",listOf("В snap-back зоне","На назначенном безопасном месте","За ограждением","Вне bight"),listOf("In snap-back zone","At designated safe position","Behind guard","Clear of bight"),0,"Всегда держись вне snap-back и bight зон.","Always stay clear of snap-back and bight zones."),
ExamQ("A19","Что проверить у лоцманского трапа?","What should be checked on a pilot ladder?",listOf("Крепление и состояние ступеней","Только цвет","Только длину","Ничего"),listOf("Securing and condition of steps","Colour only","Length only","Nothing"),0,"Трап должен быть исправен, правильно закреплён и освещён.","The ladder must be sound, secured and properly lit."),
ExamQ("A20","Что делать при неожиданном изменении давления в грузовой системе?","What if cargo system pressure changes unexpectedly?",listOf("Самостоятельно переключить клапан","Немедленно сообщить ответственному офицеру","Продолжать без доклада","Отключить сигнализацию"),listOf("Operate a valve yourself","Immediately inform responsible officer","Continue without reporting","Disable alarm"),1,"Не выполняй переключения без команды; действуй по cargo plan.","Do not operate valves without orders; follow the cargo plan."),
ExamQ("A21","Что делать при признаках утечки груза?","What should you do if cargo leakage is suspected?",listOf("Доложить и выполнить аварийную процедуру","Смыть за борт","Скрыть","Продолжить работу"),listOf("Report and follow emergency procedure","Wash overboard","Hide it","Continue operations"),0,"Немедленный доклад позволяет ограничить утечку и загрязнение.","Immediate reporting helps contain leakage and pollution."),
ExamQ("A22","Что может указывать на опасное изменение состояния судна?","What may indicate a dangerous change in vessel condition?",listOf("Необычный крен или дифферент","Обычный шум","Цвет палубы","Время суток"),listOf("Unusual list or trim","Normal noise","Deck colour","Time of day"),0,"Необычный крен или дифферент нужно немедленно доложить.","Unusual list or trim must be reported immediately."),
ExamQ("A23","Можно ли отметить проверку оборудования, если она не выполнялась?","Can you record an inspection that was not done?",listOf("Да","Нет, записи должны быть достоверными","Если попросили","Если нет времени"),listOf("Yes","No, records must be truthful","If asked","If short of time"),1,"Записи должны отражать фактически выполненную работу.","Records must reflect work actually completed."),
ExamQ("A24","Почему важно закрывать водонепроницаемые двери?","Why must watertight doors be closed as required?",listOf("Для красоты","Чтобы ограничить распространение воды","Чтобы было тише","Не важно"),listOf("Appearance","To limit flooding spread","For quietness","It does not matter"),1,"Закрытия помогают сохранить водонепроницаемость отсеков.","Closures help preserve compartment watertight integrity."),
ExamQ("A25","Что делать перед использованием лебёдки?","What should be done before using a winch?",listOf("Проверить состояние и ограждения","Снять защиту","Встать рядом с барабаном","Начать без команды"),listOf("Check condition and guards","Remove guards","Stand beside drum","Start without orders"),0,"Осмотр и соблюдение безопасной зоны обязательны.","Inspection and safe positioning are essential."),
ExamQ("A26","Какие меры важны при окраске в закрытом помещении?","What matters when painting in an enclosed space?",listOf("Вентиляция и подходящие СИЗ","Только скорость","Закрыть вентиляцию","Работать без инструктажа"),listOf("Ventilation and suitable PPE","Speed only","Stop ventilation","Work without briefing"),0,"Пары растворителей и недостаток вентиляции опасны.","Solvent vapours and poor ventilation are hazardous."),
ExamQ("A27","Можно ли сбрасывать мусор за борт без проверки правил?","May garbage be discharged without checking requirements?",listOf("Да, если далеко от берега","Нет, действуй по Garbage Management Plan и правилам","Всегда ночью","Только пластик"),listOf("Yes, far offshore","No, follow Garbage Management Plan and regulations","At night","Plastic only"),1,"Сброс регулируется; следуй плану управления мусором и указаниям офицера.","Discharge is regulated; follow the Garbage Management Plan and officer's instructions.")
,
ExamQ("A01","Сколько сигналов общей тревоги?","What is the general emergency alarm pattern?",listOf("Семь или более коротких, затем один длинный","Три длинных","Один короткий","Два длинных"),listOf("Seven or more short, followed by one long","Three long","One short","Two long"),0,"Общая тревога вызывает сбор по muster list; оставление судна — по приказу капитана.","The general emergency alarm calls for muster; abandon ship only on the Master's order."),
ExamQ("A02","Что нужно перед входом в замкнутое пространство?","What must be arranged before enclosed-space entry?",listOf("Разрешение, изоляция, газоанализ, вентиляция и готовность спасения","Только каска","Только открытый люк","Только фонарь"),listOf("Permit, isolation, atmosphere testing, ventilation and rescue arrangements","Helmet only","Open hatch only","Torch only"),0,"Невидимые опасные газы и недостаток кислорода могут быть смертельными; соблюдай SMS.","Invisible hazardous gases and oxygen deficiency can be fatal; follow the SMS."),
ExamQ("A03","Что необходимо контролировать на якорной вахте?","What is important on anchor watch?",listOf("Место, рыскание, погоду и признаки дрейфа","Только грузовой манифест","Только обороты машины","Только осадку в порту"),listOf("Position, swing, weather and signs of dragging","Cargo manifest only","Engine RPM only","Port draft only"),0,"Сравнение места и ожидаемой зоны рыскания помогает обнаружить дрейф якоря.","Comparing position with expected swing helps detect dragging."),
ExamQ("A04","Какой признак может свидетельствовать о риске столкновения?","What can indicate collision risk?",listOf("Почти постоянный пеленг и уменьшающаяся дистанция","Увеличение дистанции при уходящей цели","Одинаковый флаг","Разный цвет корпуса"),listOf("Nearly constant bearing and decreasing range","Increasing range of departing target","Same flag","Different hull colours"),0,"Стабильный пеленг при сближении — тревожный признак; учитывай всю обстановку.","Steady bearing with closing range is a warning; assess all circumstances."),
ExamQ("A05","Что означает команда Midships?","What does Midships mean as a helm order?",listOf("Руль прямо","Полный ход вперёд","Право руля","Лево руля"),listOf("Rudder amidships","Full ahead","Starboard rudder","Port rudder"),0,"Команда означает установить руль в среднее положение.","The order means bring the rudder to the amidships position."),
ExamQ("A06","Чем отличается Heading от COG?","How does heading differ from COG?",listOf("Heading — направление носа, COG — направление движения над грунтом","Это всегда одинаковые значения","Heading — скорость, COG — глубина","COG — положение руля"),listOf("Heading is bow direction; COG is direction of movement over ground","They are always identical","Heading is speed, COG is depth","COG is rudder angle"),0,"Ветер и течение могут приводить к различию курса носа и путевого угла.","Wind and current may cause heading and course over ground to differ."),
ExamQ("A07","Что показывает rudder angle indicator?","What does the rudder angle indicator show?",listOf("Фактический угол руля","Расстояние до порта","Магнитное склонение","Скорость ветра"),listOf("Actual rudder angle","Distance to port","Magnetic variation","Wind speed"),0,"Указатель позволяет сверить положение руля с заданной командой.","The indicator allows actual rudder position to be checked against the order."),
ExamQ("A08","Что означает UKC?","What does UKC mean?",listOf("Запас воды под килем","Угол перекладки руля","Скорость подхода","Время до CPA"),listOf("Under-keel clearance","Rudder angle","Approach speed","Time to CPA"),0,"UKC — расстояние между килем и дном с учётом применимых факторов.","UKC is the clearance between keel and seabed taking relevant factors into account."),
ExamQ("A09","Что означает XTD при контроле маршрута?","What does XTD mean in route monitoring?",listOf("Поперечное отклонение от маршрута","Время до столкновения","Магнитная девиация","Максимальная осадка"),listOf("Cross-track distance","Time to collision","Magnetic deviation","Maximum draft"),0,"XTD позволяет контролировать удаление от плановой линии пути.","XTD helps monitor how far the vessel is from the planned track."),
ExamQ("A10","Что показывает TCPA?","What is TCPA?",listOf("Прогнозируемое время до минимального сближения","Расстояние до горизонта","Курс по компасу","Глубина под килем"),listOf("Predicted time to closest approach","Distance to horizon","Compass heading","Depth below keel"),0,"TCPA зависит от оценённых курсов и скоростей; при манёвре прогноз меняется.","TCPA depends on estimated courses and speeds and changes when vessels manoeuvre."),
ExamQ("A11","Что означает DR в навигации?","What does DR mean in navigation?",listOf("Счисление по курсу, скорости и времени","Определение глубины","Линия связи","Проверка груза"),listOf("Dead reckoning from course, speed and time","Depth reading","Distress radio","Draft review"),0,"Счисление даёт расчётную позицию, которую нужно проверять наблюдениями.","DR estimates position and should be checked against observations."),
ExamQ("A12","Компас 100°, девиация +2°, склонение −5°. Какое истинное направление?","Compass 100°, deviation +2°, variation −5°. What is true direction?",listOf("097°","107°","103°","093°"),listOf("097°","107°","103°","093°"),0,"Используем восток плюс, запад минус: 100+2−5=97°.","East positive and west negative: 100+2−5=97°."),
ExamQ("A13","Где искать данные о циркуляции и торможении конкретного судна?","Where should vessel-specific turning and stopping data be found?",listOf("Маневренный буклет и плакат мостика","Garbage Record Book","Только таблица приливов","Muster list"),listOf("Manoeuvring booklet and wheelhouse poster","Garbage Record Book","Tide table only","Muster list"),0,"Данные зависят от конструкции, загрузки и условий маневрирования.","Manoeuvring data depend on vessel design, loading and conditions."),
ExamQ("A14","Для чего предназначена BNWAS?","What is BNWAS for?",listOf("Контроль активности вахты на мостике","Измерение глубины","Запись груза","Измерение ветра"),listOf("Monitoring bridge watch activity","Measuring depth","Recording cargo","Measuring wind"),0,"BNWAS предупреждает о возможной неработоспособности вахтенного персонала.","BNWAS helps alert to possible incapacity of bridge watch personnel."),
ExamQ("A15","Какой сигнал обозначает срочность, а не бедствие?","Which signal indicates urgency rather than distress?",listOf("PAN-PAN","MAYDAY","SECURITE","ROGER"),listOf("PAN-PAN","MAYDAY","SECURITE","ROGER"),0,"PAN-PAN используется для сообщения срочности; MAYDAY — при бедствии.","PAN-PAN is the urgency signal; MAYDAY is distress."),
ExamQ("A16","Какого цвета левый бортовой огонь?","What colour is the port sidelight?",listOf("Красный","Зелёный","Белый","Синий"),listOf("Red","Green","White","Blue"),0,"Левый бортовой огонь красный, правый зелёный.","Port sidelight is red; starboard is green."),
ExamQ("A17","Что означает MOB?","What does MOB stand for?",listOf("Человек за бортом","Магнитный пеленг","Главная машина","Портовый режим"),listOf("Man overboard","Magnetic bearing","Main engine","Port mode"),0,"MOB требует немедленного оповещения и действий по аварийной процедуре.","MOB requires immediate alerting and response under emergency procedures."),
ExamQ("A18","Что такое bight швартовного конца?","What is a mooring line bight?",listOf("Петля или изгиб троса","Тормоз лебёдки","Якорный клюз","Брашпиль"),listOf("Loop or bend of rope","Winch brake","Hawse pipe","Windlass"),0,"Не стой внутри петли: натягивающийся трос может затянуть человека.","Never stand inside a bight; a tightening line can trap a person."),
ExamQ("A19","Почему нельзя применять повреждённый лоцманский трап?","Why must a damaged pilot ladder not be used?",listOf("Риск падения при разрушении элемента","Только из-за цвета","Из-за скорости судна всегда","Потому что он заменяет радар"),listOf("Risk of falling if a component fails","Only because of colour","Always because of vessel speed","Because it replaces radar"),0,"Повреждение снижает надёжность средства доступа; доложи и не используй до разрешения.","Damage undermines access safety; report and do not use until authorized."),
ExamQ("A20","Что означает ullage?","What is ullage?",listOf("Расстояние от точки отсчёта до поверхности жидкости","Глубина за бортом","Давление масла","Расстояние до причала"),listOf("Distance from reference point to liquid surface","Depth outside ship","Oil pressure","Distance to berth"),0,"Ullage используется для контроля уровня и расчёта количества по таблицам танка.","Ullage is used for level monitoring and tank quantity calculations."),
ExamQ("A21","Каково назначение manifold на танкере?","What is the purpose of a tanker manifold?",listOf("Соединение грузовых линий судна с берегом","Управление рулём","Подъём якоря","Управление огнями"),listOf("Connect ship cargo lines to shore","Steering control","Lifting anchor","Controlling navigation lights"),0,"Manifold — узел подключения грузовых шлангов или стендеров.","The manifold is the connection point for cargo hoses or loading arms."),
ExamQ("A22","Как влияет свободная поверхность жидкости в частично заполненном танке?","How does free surface in a slack tank affect stability?",listOf("Уменьшает эффективную GM","Всегда повышает GM","Не влияет","Увеличивает прочность цепи"),listOf("Reduces effective GM","Always increases GM","Has no effect","Increases chain strength"),0,"Свободное перемещение жидкости снижает начальную поперечную остойчивость.","Free movement of liquid reduces initial transverse stability."),
ExamQ("A23","Что относится к LSA?","Which is an LSA item?",listOf("Спасательный круг","Радар","Грузовой клапан","Эхолот"),listOf("Lifebuoy","Radar","Cargo valve","Echo sounder"),0,"LSA — средства спасения, включая круги, жилеты и спасательные средства согласно оснащению судна.","LSA are life-saving appliances, including buoys, lifejackets and vessel-specific equipment."),
ExamQ("A24","Что проверяют у водонепроницаемого люка?","What should be checked on a watertight hatch?",listOf("Уплотнения, запоры, состояние и препятствия","Только краску","Только номер каюты","Только марку лага"),listOf("Seals, securing, condition and obstructions","Paint only","Cabin number only","Speed log model only"),0,"Повреждения уплотнений и запоров могут нарушить герметичность.","Damaged seals and securing devices can impair integrity."),
ExamQ("A25","Что означает SWL?","What does SWL mean?",listOf("Допустимая рабочая нагрузка","Суммарный вес судна","Скорость лебёдки","Глубина моря"),listOf("Safe working load","Total ship weight","Winch speed","Sea depth"),0,"SWL относится к допустимой нагрузке конкретного оборудования при предусмотренных условиях.","SWL is the permissible working load of equipment under specified conditions."),
ExamQ("A26","Что определяет совместимость и режим применения краски?","What determines coating compatibility and application conditions?",listOf("Инструкции производителя и паспорт безопасности","Цвет предыдущей краски","Обороты двигателя","Курс судна"),listOf("Maker instructions and safety data sheet","Colour of previous paint","Engine RPM","Ship heading"),0,"Подготовка, смешивание, вентиляция и отверждение зависят от конкретного продукта.","Preparation, mixing, ventilation and curing depend on the specific product."),
ExamQ("A27","Какое приложение MARPOL регулирует судовой мусор?","Which MARPOL Annex concerns garbage from ships?",listOf("Annex V","Annex I","Annex II","Annex VI"),listOf("Annex V","Annex I","Annex II","Annex VI"),0,"Приложение V касается мусора; пластик при обычной эксплуатации нельзя сбрасывать в море.","Annex V covers garbage; plastic discharge at sea is prohibited in normal operations.")
)

private data class ExamItem(val q:ExamQ,val order:List<Int> = q.optsRu.indices.shuffled())
private fun fullBank():List<ExamQ> = (examBank + quizBank.map {
 ExamQ(it.task,it.ru,it.en,it.options.map{p->p.second},it.options.map{p->p.first},it.correct,it.explanationRu,it.explanationEn)
}).distinctBy{it.topic + it.ru}
@Composable fun DeckMateExam(russian:Boolean,prefs:SharedPreferences, initialTopic:String?,onRunningChange:(Boolean)->Unit) {
 fun tr(ru:String,en:String)=if(russian)ru else en
 val bank=remember { fullBank() }
 var selectedTopics by remember { mutableStateOf(initialTopic?.let{setOf(it)} ?: deckTopics.map{it.id}.toSet()) }
 var requested by remember { mutableIntStateOf(0) }
 var timed by remember { mutableStateOf(true) }
 var practice by remember { mutableStateOf(false) }
 var questions by remember { mutableStateOf<List<ExamItem>>(emptyList()) }
 var index by remember { mutableIntStateOf(0) }
 var answers by remember { mutableStateOf<Map<Int,Int>>(emptyMap()) }
 var checked by remember { mutableStateOf<Set<Int>>(emptySet()) }
 var finished by remember { mutableStateOf(false) }
 var confirm by remember { mutableStateOf("") }
 var deadline by remember { mutableLongStateOf(0L) }
 var seconds by remember { mutableIntStateOf(0) }
 var historyVersion by remember { mutableIntStateOf(0) }
 val pool=bank.filter{it.topic in selectedTopics}
 val running=questions.isNotEmpty()&&!finished
 fun start(list:List<ExamQ>) {
  if(list.isEmpty())return
  questions=list.shuffled().map{ExamItem(it)};answers=emptyMap();checked=emptySet();index=0;finished=false
  seconds=list.size*60;deadline=SystemClock.elapsedRealtime()+seconds*1000L
  onRunningChange(true)
 }
 fun finish() {
  if(!running) return
  val score=questions.indices.count{answers[it]==questions[it].q.correct}
  val entry="${java.text.SimpleDateFormat("dd.MM HH:mm",java.util.Locale.getDefault()).format(java.util.Date())} · $score/${questions.size}"
  val old=prefs.getString("exam_history_v6","").orEmpty().lines().filter{it.isNotBlank()}
  val edit=prefs.edit().putString("exam_history_v6",(listOf(entry)+old).take(20).joinToString("\n"))
  questions.indices.groupBy{questions[it].q.topic}.forEach{(topic,ids)->
   val total=prefs.getInt("v6_${topic}_total",0)+ids.size
   val good=prefs.getInt("v6_${topic}_correct",0)+ids.count{answers[it]==questions[it].q.correct}
   edit.putInt("v6_${topic}_total",total).putInt("v6_${topic}_correct",good)
  }
  edit.apply();historyVersion++;finished=true;onRunningChange(false)
 }
 fun reset() { questions=emptyList();finished=false;answers=emptyMap();checked=emptySet();index=0;onRunningChange(false) }
 BackHandler(enabled=running) { confirm="exit" }
 LaunchedEffect(running,deadline,timed,practice) {
  if(running&&timed&&!practice) {
   while(true) {
    seconds=((deadline-SystemClock.elapsedRealtime()+999)/1000).coerceAtLeast(0).toInt()
    if(seconds==0){finish();break}
    delay(250)
   }
  }
 }
 if(confirm.isNotEmpty()) AlertDialog(onDismissRequest={confirm=""},title={Text(if(confirm=="exit")tr("Прервать тест?","Abort test?") else tr("Завершить тест?","Finish test?"))},
 text={Text(if(confirm=="exit")tr("Текущие ответы не сохранятся.","Current answers will not be saved.") else tr("Без ответа: ${questions.size-answers.size}","Unanswered: ${questions.size-answers.size}"))},
 confirmButton={TextButton(onClick={val exit=confirm=="exit";confirm="";if(exit)reset() else finish()}){Text(tr("Да","Yes"))}},dismissButton={TextButton(onClick={confirm=""}){Text(tr("Продолжить","Continue"))}})
 Column(Modifier.fillMaxSize().padding(12.dp)) {
  if(questions.isEmpty()) {
   Text(tr("Тренировка и экзамен","Practice and exam"),style=MaterialTheme.typography.headlineSmall)
   LazyColumn(Modifier.weight(1f),contentPadding=PaddingValues(vertical=10.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
    item { Text(tr("Режим","Mode"),style=MaterialTheme.typography.titleMedium);Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
     FilterChip(selected=!practice,onClick={practice=false},label={Text(tr("Экзамен","Exam"))})
     FilterChip(selected=practice,onClick={practice=true},label={Text(tr("Обучение","Practice"))})
    };Text(if(practice)tr("Разбор после каждого ответа.","Feedback after each submitted answer.") else tr("Ответы и объяснения в конце.","Answers and explanations at the end."),style=MaterialTheme.typography.bodySmall)
    if(!practice)Row(verticalAlignment=Alignment.CenterVertically){Text(tr("Таймер: 1 минута на вопрос","Timer: 1 minute per question"),Modifier.weight(1f));Switch(timed,{timed=it})} }
    item { Text(tr("Выбор тем · ${selectedTopics.size}/27","Select topics · ${selectedTopics.size}/27"),style=MaterialTheme.typography.titleMedium)
     Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){OutlinedButton({selectedTopics=deckTopics.map{it.id}.toSet()}){Text(tr("Все темы","All topics"))};OutlinedButton({selectedTopics=emptySet()}){Text(tr("Снять выбор","Clear"))}}
    }
    items(deckTopics,key={it.id}){t->
     val total=prefs.getInt("v6_${t.id}_total",0)
     val good=prefs.getInt("v6_${t.id}_correct",0)
     Row(Modifier.fillMaxWidth().clickable{selectedTopics=if(t.id in selectedTopics)selectedTopics-t.id else selectedTopics+t.id},verticalAlignment=Alignment.CenterVertically) {
      Checkbox(t.id in selectedTopics,{v->selectedTopics=if(v)selectedTopics+t.id else selectedTopics-t.id})
      Column(Modifier.weight(1f)){Text("${t.id} · ${if(russian)t.ru else t.en}");Text("${bank.count{it.topic==t.id}} ${tr("вопросов","questions")}"+if(total>0)" · ${good*100/total}% (${tr("прогресс","accuracy")})" else "",style=MaterialTheme.typography.bodySmall)}
     }
    }
    item { Text(tr("Количество вопросов","Number of questions"),style=MaterialTheme.typography.titleMedium)
     listOf(0,5,10,20,40).filter{it==0||it<=pool.size}.chunked(3).forEach { group -> Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){group.forEach { n->FilterChip(selected=requested==n,onClick={requested=n},label={Text(if(n==0)tr("Все ${pool.size}","All ${pool.size}")else n.toString())})}} }
    }
    item { val history=remember(historyVersion){prefs.getString("exam_history_v6","").orEmpty()};if(history.isNotBlank()){Text(tr("История попыток","Attempts"),style=MaterialTheme.typography.titleMedium);Text(history,style=MaterialTheme.typography.bodyMedium)} }
   }
   Button(onClick={
    val limit=if(requested==0)pool.size else requested.coerceAtMost(pool.size)
    // Round-robin sample across selected topics, then randomize presentation.
    val byTopic=pool.groupBy{it.topic}.values.map{it.shuffled()}
    val ordered=(0 until (byTopic.maxOfOrNull{it.size}?:0)).flatMap{ depth->byTopic.shuffled().mapNotNull{it.getOrNull(depth)}}
    start(ordered.take(limit))
   },enabled=pool.isNotEmpty(),modifier=Modifier.fillMaxWidth()){Text(tr("Начать · ${if(requested==0)pool.size else requested.coerceAtMost(pool.size)} вопросов","Start · ${if(requested==0)pool.size else requested.coerceAtMost(pool.size)} questions"))}
  } else if(finished) {
   val score=questions.indices.count{answers[it]==questions[it].q.correct}
   val wrong=questions.indices.filter{answers[it]!=questions[it].q.correct}
   Text(tr("Результат","Result"),style=MaterialTheme.typography.headlineSmall)
   Text("$score / ${questions.size} · ${score*100/questions.size}%",style=MaterialTheme.typography.displaySmall,color=MaterialTheme.colorScheme.primary)
   Text(tr("Неверных или пропущенных: ${wrong.size}","Incorrect or skipped: ${wrong.size}"))
   LazyColumn(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(8.dp),contentPadding=PaddingValues(vertical=8.dp)) {
    item { Text(tr("Результаты по темам","Topic results"),style=MaterialTheme.typography.titleMedium) }
    items(questions.indices.groupBy{questions[it].q.topic}.toList().sortedBy{it.first}){(id,ids)-> Text("$id · ${ids.count{answers[it]==questions[it].q.correct}}/${ids.size}") }
    item { Text(tr("Разбор ответов","Review answers"),style=MaterialTheme.typography.titleMedium) }
    items(questions.indices.toList()){ i ->
     val q=questions[i].q;val options=if(russian)q.optsRu else q.optsEn;val correct=answers[i]==q.correct
     Card(Modifier.fillMaxWidth()){Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(4.dp)){
      Text("${q.topic} · "+if(correct)tr("Верно","Correct")else tr("Ошибка","Incorrect"),color=if(correct)androidx.compose.ui.graphics.Color(0xFF16804A)else MaterialTheme.colorScheme.error)
      Text(if(russian)q.ru else q.en,style=MaterialTheme.typography.titleSmall)
      Text(tr("Твой ответ: ","Your answer: ")+(answers[i]?.let{options[it]}?:tr("Пропущен","Skipped")))
      Text(tr("Правильный: ","Correct: ")+options[q.correct],color=MaterialTheme.colorScheme.primary)
      Text(if(russian)q.explainRu else q.explainEn)
     }}
    }
   }
   Button(onClick={start(wrong.map{questions[it].q})},enabled=wrong.isNotEmpty(),modifier=Modifier.fillMaxWidth()){Text(tr("Повторить ошибки","Retry mistakes"))}
   OutlinedButton(onClick={reset()},modifier=Modifier.fillMaxWidth()){Text(tr("Новый тест","New test"))}
  } else {
   val current=questions[index];val q=current.q;val opts=if(russian)q.optsRu else q.optsEn
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){Text("${q.topic} · ${index+1}/${questions.size}");if(timed&&!practice)Text("%02d:%02d".format(seconds/60,seconds%60))}
   LinearProgressIndicator(progress={answers.size.toFloat()/questions.size},modifier=Modifier.fillMaxWidth().padding(vertical=8.dp))
   Text(tr("Ответов: ${answers.size}/${questions.size}","Answered: ${answers.size}/${questions.size}"),style=MaterialTheme.typography.bodySmall)
   LazyColumn(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(8.dp),contentPadding=PaddingValues(vertical=8.dp)){
    item { Text(if(russian)q.ru else q.en,style=MaterialTheme.typography.titleLarge) }
    items(current.order){i->
     val locked=practice&&index in checked
     val highlight=locked&&i==q.correct
     Card(modifier=Modifier.fillMaxWidth().clickable(enabled=!locked){answers=answers+(index to i)},colors=CardDefaults.cardColors(containerColor=if(highlight)MaterialTheme.colorScheme.primaryContainer else if(answers[index]==i)MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant)){
      Row(Modifier.padding(10.dp),verticalAlignment=Alignment.CenterVertically){RadioButton(selected=answers[index]==i,onClick=if(locked)null else ({ answers=answers+(index to i) }));Text(opts[i],Modifier.weight(1f))}
     }
    }
    if(practice&&index in checked) item { Text(if(answers[index]==q.correct)tr("Правильно","Correct")else tr("Неправильно. Ответ: ","Incorrect. Answer: ")+opts[q.correct],color=MaterialTheme.colorScheme.primary);Text(if(russian)q.explainRu else q.explainEn) }
   }
   if(practice&&index !in checked)Button(onClick={checked=checked+index},enabled=answers.containsKey(index),modifier=Modifier.fillMaxWidth()){Text(tr("Проверить ответ","Check answer"))}
   Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
    OutlinedButton(onClick={index--},enabled=index>0,modifier=Modifier.weight(1f)){Text(tr("Назад","Back"))}
    Button(onClick={if(index==questions.lastIndex){if(answers.size<questions.size)confirm="finish" else finish()}else index++},modifier=Modifier.weight(1f),enabled=!practice||index in checked){Text(if(index==questions.lastIndex)tr("Завершить","Finish")else tr("Далее","Next"))}
   }
   Row(horizontalArrangement=Arrangement.SpaceBetween,modifier=Modifier.fillMaxWidth()){
    TextButton(onClick={confirm="exit"}){Text(tr("Прервать","Abort"))}
    if(!practice)TextButton(onClick={confirm="finish"}){Text(tr("Завершить досрочно","Finish early"))}
   }
  }
 }
}
