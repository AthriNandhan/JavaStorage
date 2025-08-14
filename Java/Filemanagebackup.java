import java.io.*;
import java.util.*;

//need to write missing statements as well
//name is ! rno is @ # is subject $is rno

public class Filemanage {
    static int cursor;  
    static String filepath = "Storage.txt";
    static File f = new File(filepath);
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static Scanner sc = new Scanner(System.in);
    public static void creator() throws IOException {
        BufferedWriter fw = new BufferedWriter(new FileWriter(filepath,true)); // here true and false states if it will append or overwrite

      
    }
    public static int prompt() throws IOException {
        System.out.println("Would you like to read or write");
        System.out.println("1: Read");
        System.out.println("2: Write");
        System.out.println("3: exit");
        int x = sc.nextInt();
        return x;
    }
    

    public static int readfuns() throws IOException {
        System.out.println("The available read operations are");
        System.out.println("1 : Get the Student name");
        System.out.println("2 : Get the Student's rollno");
        System.out.println("3 : Get the subject");
        System.out.println("4 : Get the marks");
        System.out.println("0: Exit program ");
        System.out.println("Please input your desired input");
        int x = sc.nextInt();
        return x;
    }
    public static String getname(String x) throws IOException {
        FileInputStream fin = new FileInputStream(filepath);
        String outstr="";
        int s1=-1,flag=0;
        do {
            s1 = fin.read();
            if((char)s1=='!') {
                do {
                    s1=fin.read();
                    outstr = outstr + (char)s1;
                } while (s1!=' '&&s1!='\n');
            }
        } while(s1!=-1 && flag==0);
        String output = outstr.substring(0,outstr.length()-1);
        return output;
    }
    public static String getrollno(String x) throws IOException {
             FileInputStream fin = new FileInputStream(filepath);
        String outstr="";
        int s1=-1,flag=0;
        do {
            s1 = fin.read();
            if((char)s1=='@') {
                do {
                    s1=fin.read();
                    outstr = outstr + (char)s1;
                } while (s1!=' '&&s1!='\n');
            }
        } while(s1!=-1 && flag==0);
        String output = outstr.substring(0,outstr.length()-1);
        return output;
    }
    public static String getsubject(String x) throws IOException {
           FileInputStream fin = new FileInputStream(filepath);
        String outstr="";
        int s1=-1,flag=0;
        do {
            s1 = fin.read();
            if((char)s1=='#') {
                do {
                    s1=fin.read();
                    outstr = outstr + (char)s1;
                } while (s1!=' '&&s1!='\n');
            }
        } while(s1!=-1 && flag==0);
        String output = outstr.substring(0,outstr.length()-1);
        return output;
            
        }
    public static String getmarks(String x) throws IOException {
         FileInputStream fin = new FileInputStream(filepath);
        String outstr="";
        int s1=-1,flag=0;
        do {
            s1 = fin.read();
            if((char)s1=='$') {
                do {
                    s1=fin.read();
                    outstr = outstr + (char)s1;
                } while (s1!=' '&&s1!='\n');
            }
        } while(s1!=-1 && flag==0);
        String output = outstr.substring(0,outstr.length()-1);
        return output;
            
        }
    
    public static int writefuns() throws IOException {
        System.out.println("The available write functions are");
        System.out.println("1 : Add a Student name");
        System.out.println("2 : Add a Student's marks");
        System.out.println("3 : Add a rollno");
        System.out.println("4 : Add a Subject");
        System.out.println("0: Exit program");
        int x = sc.nextInt();
        return x;
    }
    public static void addname(String name) throws IOException{
        //!
        BufferedWriter fw =  new BufferedWriter(new FileWriter(filepath,true));
        System.out.println("inside adding name function");
        fw.newLine();
        fw.append("!"+ name);
        fw.close();
    }
    public static void addrno(String rno) throws IOException {
        //@
        BufferedWriter fw =  new BufferedWriter(new FileWriter(filepath,true));
        System.out.println("inside adding rno function");
        fw.append("@"+ rno);
        fw.close();
    }
    public static void addsub(String sub) throws IOException {
        //#
        BufferedWriter fw =  new BufferedWriter(new FileWriter(filepath,true));
        System.out.println("inside adding addsub function");
        fw.append("#"+ sub);
        fw.close();;
    }
    public static void addmarks(String marks) throws IOException {
        //$
        BufferedWriter fw =  new BufferedWriter(new FileWriter(filepath,true));
        System.out.println("inside adding addmarks function");
        fw.append("$"+ marks);
        fw.close();;
    }
    
    
public static void main(String[] args) throws IOException {
        String temp = "help";
        Filemanage.creator();
        
        switch((char)Filemanage.prompt()) {
            case 1 : 
                    switch ((char)Filemanage.readfuns()) {
                    case 1 : String name = Filemanage.getname(filepath);
                             System.out.println("The name found is " + name);
                             break;
                    case 2 : String rollno = Filemanage.getrollno(filepath);
                             System.out.println("The rollno found is " + rollno);
                             break;
                    case 3 : String subname = Filemanage.getsubject(filepath);
                             System.out.println("The subject is " + subname);
                             break;
                    case 4 : String marks = Filemanage.getmarks(filepath);
                             System.out.println("The marks found are " + marks);
                             break;
                    case 0 : System.exit(0);
                    default:System.out.println("given input is invalid");
                    }
                    break;
            case 2 : 
                    switch((char)Filemanage.writefuns()) {
                    case 1 : System.out.println("Input name : ");
                             String name = br.readLine();
                             Filemanage.addname(name);
                             System.out.println(name + " has been added!");
                             break;
                             case 2 : System.out.println("Input rollno");
                             String rollno =  br.readLine();
                             Filemanage.addrno(rollno);
                             System.out.println(rollno + " has been added!");
                             break;
                             case 3 : System.out.println("Input subject");
                             String sub =  br.readLine();
                             Filemanage.addsub(sub);
                             System.out.println(sub + " has been added!");
                             break;
                             case 4 : System.out.println("Input marks");
                             String marks =  br.readLine();
                             Filemanage.addmarks(marks);
                             System.out.println(marks + " has been added!");
                             break;
                    case 0 : System.out.println("Program exiting");
                             System.exit(0);
                             break;
                    }
                    break;
            default: System.out.println("the given input is invalid");
                    break;
        
        }   
    
}
}