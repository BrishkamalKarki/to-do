// To-Do App in Console
import kotlin.collections.mutableListOf
import kotlin.collections.lastIndex
import kotlin.io.readLine
import kotlin.io.print
import kotlin.io.println
import kotlin.text.toInt
import kotlin.math.ceil
import kotlin.math.tan
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.sql.Date
import java.io.File
import sun.tools.jar.resources.jar

val RESET = "\u001B[0m"
val RED = "\u001B[31m"
val GREEN = "\u001B[32m"
val BLUE = "\u001B[34m"
val CYAN = "\u001B[36m"
val YELLOW = "\u001B[33m"
val SAVECURSOR	= "\u001B[s"
val LOADCURSOR = "\u001B[u"
val CLRLINE = "\u001B[K"
val BACKSPC = "\u001B[3D"
val MOVECURSOR1LINE = "\u001B[A"
val CLS = "\u001B[H\u001B[2J"

fun main(){
  //loading the main menu 
  val menu = Menu()
  while (true){
    val mode:Int = menu.showMainMenu() 

    val manager = Manager()

    when(mode){ 
      1 -> manager.addTask() 
      2 -> manager.viewTasks() 
      3 -> manager.updateTask()
      4 -> manager.deleteTasks()
      5 -> manager.markTaskDone()
      6 -> break
      } 
  }
} 

class Menu(){ 
  fun showMainMenu(): Int{ 
    var choice: Int = 0 
        println(CLS) 
        val topics = listOf<String>( 
          "1. ADD TASK", 
          "2. VIEW TASK", 
          "3. UPDATE TASK", 
          "4. DELETE TASK", 
          "5. MARK TASK DONE",
          "6. EXIT") 

        while (choice !in 1..6) {
          println("${BLUE} MAIN MENU\n")
          for (topic in topics){
              println("$CYAN$topic")
          }
          println(RESET)
          print("\n CHOICE : ")
          choice = readLine()?.toIntOrNull() ?: 0
          if (choice !in 1..6){
              println("$RED INVALID INPUT! $RESET")
              Thread.sleep(1000 )
              print(CLS)
          }
        }
        print(CLS)
    return choice
  }
}

enum class TaskPriority(val level: Int){
  HIGH(3),
  MED(2),
  LOW(1)
}

class Manager(){
  
  var tasks: MutableList<String> = mutableListOf()
  var task: String = ""
  var taskFile = File("tasks.txt")
  var priority: Int = 0
  var content: MutableList<String> = mutableListOf()
  
  fun addTask(){
    val dateTime = LocalDateTime.now()
 
    while (priority !in 1..3){
      println("$CLS$BLUE WRITE A TASK TO ADD: (Date and Time will be automatically configured) $RESET")
      task = readLine().toString()
      if (task.length == 0) continue
      println("$CLS")

      println("$CLS$CYAN ENTER THE PRIORITY:")
      println("1. HIGH")
      println("2. MED")
      println("3. LOW$RESET")
      print("\n\n CHOICE : ")
      priority = readln().toIntOrNull()?:0
      if (priority !in 1..3){
        println("$RED INVALID OPTION! $RESET")
      }
    }
    taskFile.appendText(task + "\t" + "TOBEDONE" + "\t" + dateTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a")) + "\t" + priority + "\n")
  }

  fun viewTasks(){
    while (priority !in 1..4){
      println("$CLS$BLUE ENTER THE PRIORITY:") 
      println("${CYAN}1. HIGH") 
      println("2. MED") 
      println("3. LOW") 
      println("4. SHOW ALL TASKS") 
      print("\n\n$RESET CHOICE : ") 
      priority = readln().toIntOrNull()?:0
    }
    val lines = taskFile.readLines()
    var i = 1
    println("$CLS$BLUE TASKS:") 
    for (line in lines){
      content = line.split("\t").toMutableList()
      if (content[3].toInt() == priority || priority == 4){
        println("$CYAN$i. ${content[0]}$RESET$RED    ${content[1]}$RESET    ${when(content[3].toInt()){
        1 -> "HIGH"
        2 -> "MED"
        else -> "LOW"
          }
        } : ${content[2]}")
        i++
      }
    }
    print("$CYAN PRESS ENTER TO GO TO MAIN MENU ")
    val go = readln()
  }

  fun updateTask(){
    var taskNo: Int = 0
    val lines = taskFile.readLines()
    var i = 1
    while (taskNo !in 1..(lines.lastIndex+1)){
      println("$CLS$BLUE ENTER THE TASK NO TO EDIT:")
      taskNo = readln().toIntOrNull()?:0
      print("\n\n$RESET CHOICE : ")
    }
    print(CLS) 

    println("$BLUE ENTER TASK NEW NAME:$RESET") 
    val newTask = readln() 

    println(CLS) 
    while (priority !in 0..3){ 
      println("$CLS$BLUE ENTER THE PRIORITY:") 
      println("${CYAN}1. HIGH") 
      println("2. MED") 
      println("3. LOW") 
      print("\n\n$RESET CHOICE : ") 
      priority = readln().toIntOrNull()?:0
    }
    
    for (line in lines){ 
      content = line.split("\t").toMutableList()
      if (i == taskNo){  
        if (newTask.length != 0){ 
          content[0] = newTask 
        } 
        if (priority in 1..3){ 
            content[3] = priority.toString() 
        } 
        break 
      } 
      i++ 
    } 
    
    taskFile.writeText("")
    i = 1
    for (line in lines){
      if (i == taskNo){
        taskFile.appendText("${content[0]}   ${content[1]}   ${content[2]}   ${content[3]}\n")
      }
      else{
        taskFile.appendText(line + "\n")
      }
      i++
    }
    
  }

  fun deleteTasks(){
    var taskToDel: String
    var i = 1
    while(true){
      println("${CLS}${BLUE} ENTER THE TASKS NO TO DELETE TASKS: (Task can be selected multiple seperating with space)$RESET")
      taskToDel = readln() 
      val lines = taskFile.readLines().toMutableList() 
      val tasksNoSt = taskToDel.split(" ").toMutableList()
      val tasksNo = tasksNoSt.map{ it.toInt() }
      val tasksToWr: MutableList<String> = mutableListOf()
      taskFile.writeText("") 
      for (line in lines){ 
          if (i !in tasksNo){ 
            tasksToWr.add(line)
          } 
        i++ 
      } 
      for (task in tasksToWr){ 
        taskFile.appendText("${task}\n") 
      } 
      break
    }
  }

    fun markTaskDone(){
    var taskToDel: String
    var i = 1
    while(true){
      println("${CLS}${BLUE} ENTER THE TASKS NO TO MARK TASK DONE: (Task can be selected multiple seperating with space)$RESET")
      taskToDel = readln() 
      val lines = taskFile.readLines().toMutableList() 
      val tasksNoSt = taskToDel.split(" ").toMutableList()
      val tasksNo = tasksNoSt.mapNotNull{ it.toIntOrNull() }
      val tasksToMrk: MutableList<String> = mutableListOf()
      taskFile.writeText("") 
      for (line in lines){ 
        val content = line.split("\t")
          if (i in tasksNo){ 
            tasksToMrk.add((content[0] + "\tALRDDONE\t" + content[2] + "\t" + content[3]))
          }
          else{
            tasksToMrk.add(line)
          }
        i++ 
      } 
      for (task in tasksToMrk){ 
        taskFile.appendText("${task}\n") 
      } 
      break        
    }
  }
  

}