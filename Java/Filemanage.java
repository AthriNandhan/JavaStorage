import java.io.*;
import java.util.*;

public class Filemanage {
static int indexnames=0,indexrnos=0,indexmarks=0,index=-2;  
static int countnames=-1,countrnos=-1,countmarks=-1;
static boolean iszero=false;
static String filepath = "JavaFileManagement.txt";
static String globalFile= "",globalnames="",globalrnos="",globalmarks="";
static File f = new File(filepath);
static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
static Scanner sc = new Scanner(System.in);

public static void Refresh() throws IOException {
   
    BufferedWriter fw = new BufferedWriter(new FileWriter(filepath,true));
    File f = new File(filepath);
    //below condition checks if the file is empty and appends oure needed sectiosn
            if(f.length()==0) {
                String newstuff = "!Names!\n@Rollno@\n#TotalMarks#\n";
                fw.append(newstuff);
                fw.close();
            } 
    //adding the whole file to globalFile
    FileInputStream fgl = new FileInputStream(filepath);
    int s1 = 0;
    //resetting the globalfile to empty before adding the content being read
    globalFile = "";
    globalnames="";
    globalrnos="";
    globalmarks="";
    while(s1!=-1) {
        s1 = fgl.read();        
        globalFile = globalFile + (char)s1;
    }
    //removing garbage value from the end
    globalFile = globalFile.substring(0,globalFile.length()-1);
    
    
    //creating 3 strings of the sections and marking indices of their ends
    FileInputStream fin = new FileInputStream(filepath);
    s1=0;
    index = -2;
    countnames = -1;
    iszero =false;
    while(s1!='@') {
        index++;
        s1=fin.read();
        if(s1=='0')
        iszero =true;
        if(s1!='@' && iszero==true)
        globalnames = globalnames + (char)s1;
        //counting the no of entires in names
        if(s1=='\n') {
            countnames++;
        }
    }
    indexnames = index;
    countrnos = -1;
    iszero=false;
    while(s1!='#') {
        index++;
        s1=fin.read();
        if(s1=='0')
        iszero=true;
        if(s1!='#' && iszero==true)
        globalrnos = globalrnos + (char)s1;
        //counting the no of entires in rollno
        if(s1=='\n') {
            countrnos++;
        }
    }
    indexrnos = index;
    countmarks=-1;
    iszero=false;
    while(s1!=-1) {
        index++;
        s1=fin.read();
        if(s1=='0')
        iszero=true;
        if(s1!=-1 && iszero==true)
        globalmarks = globalmarks +(char)s1;
        //counting the no of entires in marks
        if(s1=='\n') {
            countmarks++;
        }
    }
    indexmarks = index ;        
    
}

public static int mainprompt() throws IOException {
    System.out.println("Would you like to read or write");
    System.out.println("1: Write");
    System.out.println("2: Read");
    System.out.println("3: Selection");
    System.out.println("0: Exit");
    int x = sc.nextInt();
    return x;
}
public static void writefunctions() throws IOException { 
    writename();
    writerno();
    writemarks();
    
}
public static void writename() throws IOException{
    //!
    System.out.println("Give an input name");
    String name = br.readLine();
    //adding index before creating global file
    name = String.valueOf(countnames) + " " +  name;
    BufferedWriter fw =  new BufferedWriter(new FileWriter(filepath,false));
    StringBuilder globaladdname = new StringBuilder(globalFile);
    globaladdname.insert(indexnames,"\n" + name);
    fw.append(globaladdname);
    fw.close();
    Filemanage.Refresh();
}
public static void writerno() throws IOException {  
    System.out.println("Give an input rollno");
    String rno = br.readLine();
    //adding index before creating global file string
    rno = String.valueOf(countrnos) + " " + rno;
    BufferedWriter fw =  new BufferedWriter(new FileWriter(filepath,false));
    StringBuilder globaladdrno = new StringBuilder(globalFile);
    globaladdrno.insert(indexrnos,"\n" + rno);
    fw.append(globaladdrno);
    fw.close();
    Filemanage.Refresh();
}
public static void writemarks() throws IOException {
    System.out.println("Give input marks");
    String marks = br.readLine();
    //adding index before creating global file string
    marks = countmarks + " " + marks;
    BufferedWriter fw =  new BufferedWriter(new FileWriter(filepath,false));
    
    StringBuilder globaladdmark = new StringBuilder(globalFile);
    globaladdmark.insert(indexmarks,"\n" + marks);
    fw.append(globaladdmark);
    fw.close();
    Filemanage.Refresh();
}
 
public static void readfunctions() throws IOException {
    switch(readprompt()) {
        case 1 : readnames();
                break;
        case 2 : readrnos();
                break;
        case 3 : readmarks();
                break;
        case 4 : return;
        default:System.out.println("Invalid input"); 
    }
}
public static int readprompt() throws IOException {
    System.out.println("The available read operations are");
    System.out.println("1 : Get all Student names");
    System.out.println("2 : Get all Student's rollno");
    System.out.println("3 : Get all marks");
    System.out.println("4 : Return");
    System.out.println("0: Exit program");
    int x = sc.nextInt();
    return x;
}
public static void readnames() throws IOException {
    System.out.println("The names list is \n" + globalnames);
}
public static void readrnos() throws IOException {
    System.out.println("The rollnos list is \n" + globalrnos);
}
public static void readmarks() throws IOException {
    System.out.println("The list of marks is \n" + globalmarks);
}
/* public static void readfile() throws IOException {
    System.out.println("The entire file is printed out below ");
    System.out.println(globalnames+ " " +globalrnos + " " + globalmarks);
}
*/
public static void selectfunctions() throws IOException {
    switch(selectprompt()) {
        case 1 : selectbyname();
                 break;
        case 2 : selectbyrno();
                 break;
        case 3 : selectbymark();
                 break;
        case 4 : return;
                
        default:System.out.println("Invalid input");
    }
}
public static int selectprompt() throws IOException {
    System.out.println("The available Selection operations are");
    System.out.println("1 : Selection by name");
    System.out.println("2 : Selection by rno");
    System.out.println("3 : Selection by marks");
    System.out.println("4 : Return");
    int x = sc.nextInt();
    return x;
}

public static void selectbyname() throws IOException {
    System.out.println("Inside Selection by name function - Please type one of the names below to fetch details");
    readnames();
    String targetname = br.readLine();
    String targetname_rno="",targetname_marks="";
    int s1 =0,j=0;
    int i = globalnames.indexOf(targetname); // index of the target inside the string
    int currentindex = 0;  //index of the targetname in the list
    // this can be optimised by directly going back 2 characters in globalnames from index i
    if(i>0) {
    for(j =0;j<i;j++) {
        s1 = globalnames.charAt(j);
        if(s1=='\n')
        currentindex++;
    }
    //current index is found
    //finding the rno of same index 
    i = globalrnos.indexOf(String.valueOf(currentindex));
        for(j=i+2,s1=0;s1!='\n';j++) {
            s1 = globalrnos.charAt(j);
            targetname_rno = targetname_rno + (char)s1;
        }
    //finding the marks of the same index
    i = globalmarks.indexOf(String.valueOf(currentindex));
        for(j=i+2,s1=0;s1!='\n';j++) {
            s1 = globalmarks.charAt(j);
            targetname_marks = targetname_marks + (char)s1;
        }
    System.out.print("Rollno of " + targetname + " is " + targetname_rno);
    System.out.print("Marks of " + targetname + " is " + targetname_marks);
    } else {
        System.out.println("The input isnt found in the names list");
    }
}
public static void selectbyrno() throws IOException {
    System.out.println("Inside Selection by rollno function - Please type one of the roll numbers below to fetch details");
    readrnos();
    String targetrno = br.readLine();
    String targetrno_name="",targetrno_marks="";
    int s1 =0,j=0;
    int i = globalrnos.indexOf(targetrno); // index of the target inside the string
    int currentindex = 0;  //index of the targetname in the list
    if(i>0) {
    for(j =0;j<i;j++) {
        s1 = globalrnos.charAt(j);
        if(s1=='\n')
        currentindex++;
    }
    //current index is found
    //finding the name of same index 
    i = globalnames.indexOf(String.valueOf(currentindex));
        for(j=i+2,s1=0;s1!='\n';j++) {
            s1 = globalnames.charAt(j);
            targetrno_name = targetrno_name + (char)s1;
        }
    //finding the marks of the same index
    i = globalmarks.indexOf(String.valueOf(currentindex));
        for(j=i+2,s1=0;s1!='\n';j++) {
            s1 = globalmarks.charAt(j);
            targetrno_marks = targetrno_marks + (char)s1;
        }
    System.out.print("Rollno of " + targetrno + " is " + targetrno_name);
    System.out.print("Marks of " + targetrno + " is " + targetrno_marks);
    } else {
        System.out.println("The input isnt found in the roll numbers list");
    }
}
public static void selectbymark() throws IOException { 
    System.out.println("Inside Selection by marks function - Please choose of the marks listed below to fetch details of the student who scored it");
    readmarks();
    String targetmarks = br.readLine();
    String targetmarks_name="",targetmarks_rno="";
    int s1 =0,j=0;
    int i = globalmarks.indexOf(targetmarks); // index of the target inside the string
    int currentindex = 0;  //index of the targetname in the list
    if(i>0) {
    for(j =0;j<i;j++) {
        s1 = globalmarks.charAt(j);
        if(s1=='\n')
        currentindex++;
    }
    //current index is found
    //finding the name of same index 
    i = globalnames.indexOf(String.valueOf(currentindex));
        for(j=i+2,s1=0;s1!='\n';j++) {
            s1 = globalnames.charAt(j);
            targetmarks_name = targetmarks_name + (char)s1;
        }
    //finding the rno of the same index
    i = globalrnos.indexOf(String.valueOf(currentindex));
        for(j=i+2,s1=0;s1!='\n';j++) {
            s1 = globalrnos.charAt(j);
            targetmarks_rno = targetmarks_rno + (char)s1;
        }
    System.out.print("Name of Student with marks " + targetmarks + " is " + targetmarks_name);
    System.out.print("Rollno of Student with marks " + targetmarks + " is " + targetmarks_rno);
    } else {
        System.out.println("The input isnt found in the roll numbers list");
    }
}

public static void main(String[] args) throws IOException {
    Refresh();
    
    //inital prompt switch case
    while(true) {
    switch(mainprompt()) {
        case 1: writefunctions();
                break;
        case 2: readfunctions();
                break;
        case 3 :selectfunctions();
                break;
        case 0: System.exit(0);
        default:System.out.println("Invalid input");
    }}}}
