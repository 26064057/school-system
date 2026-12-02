/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.schoolreport;

/**
 *
 * @author netha
 */
import java.util.*;
public class Elgrande {

//CREATING SCANNER OBJECT
static Scanner input = new Scanner(System.in);

//creating array list
static ArrayList<String> surname =new ArrayList<>();
static ArrayList<String> ID = new ArrayList<>();
static ArrayList<String> SubjectID =new ArrayList<>();
static ArrayList<String> names = new ArrayList<>();
static ArrayList<String> subject = new ArrayList<>();
static ArrayList<String> marks = new ArrayList<>();
static ArrayList<String> marksID = new ArrayList<>();
       
    
    
 public static String IdGenerator(){
     
     //creating an object for Random number generation;
     Random random = new Random();
     
     String id;
    
     
     //creating a do while loop
     do{
         int number =1000000+ random.nextInt(1000000);
         id = String.format("%07d", number);
         }while((ID.contains(id)));
     
     //returning id
     return id;
    }    
  
 
 
 
 
 
 
 public static String DisplayMain(){
     
     System.out.println("_______________________________________________________");
     System.out.println("MASEKO SCHOOL(LET THE FIRE BURN)");
     System.out.println("_______________________________________________________");
     System.out.print("(1) Register the student\n(2) Enter student marks\n(3) Search the student\n(4) Edit student details\n(5) Delete the student\n(6) print student report\n(7) Exist \n ");
     System.out.println("_______________________________________________________");
     System.out.print("Enter your option: ");
    
     //inpute
     String option =input.nextLine();
     
     return option;
    }     
    
   
  
 
 
 
 
 
 public static void Register(){
  
     //assing id returned value
     
     String id =IdGenerator();
     String studentName;
    
     do{
         System.out.print("Enter the student name(s): ");
         studentName =input.nextLine();
       }while(studentName.isEmpty());
         
         
     ID.add(id);
     names.add(studentName);
     String studentSurname;
     
     do{
         System.out.print("Enter the student surname: ");
         studentSurname = input.nextLine();
        }while(studentSurname.isEmpty());  
     
     surname.add(studentSurname);
     // entering the subjects.
     System.out.println("Enter the Subjects (type |DONE| when finished)");
     
     int i =1; 
     while(true){
         String Subjects;
         do{
             System.out.print(i+": ");
             Subjects= input.nextLine();
             if(Subjects.isEmpty()){
                 System.out.println("ENTER A SUBJECT");
                }
            }while(Subjects.isEmpty());
         
         if (Subjects.equalsIgnoreCase("Done")){
             break;
            }
         i++;
         marks.add("____");
         SubjectID.add(id);
         subject.add(Subjects);
         marksID.add(id);
        }
     
     System.out.println("_______________________________________________________");
     System.out.println("Student details successfully saved!!!!\nSTUDENT ID: "+id);
    }

 
 
 
 
 
 
 
 public static void RecordMarks(){
     System.out.println("_______________________________________________________");
                                                                                
     String id;                                                                 
     
     do{
         System.out.print("Enter the student ID: ");
         id =input.nextLine();
        }while(id.isEmpty()); 
     
     boolean choice = false;
     
     int ArraySize =ID.size();
     int i = 0;
     
     while (i<ArraySize){
          
         
          if(id.equals(ID.get(i))){
             
             System.out.println("________________________________________________");
             System.out.println("THE STUDENT IS: "+surname.get(i).toUpperCase()+"  "+names.get(i).toUpperCase());
             System.out.println("________________________________________________");
             
             choice = true;
             break;
            }
         
     
         i++;        
        }
     
    
     if (!choice){
         
         System.out.println("STUDENT NOT FOUND");
        }
     
     
     
     
     
     int j  = 0; 
     int size = subject.size();
     
     
     boolean valid = false;
     boolean Decision =false;
     
     while(!valid){
         
         try{
             while(j<size){
                 
                 if(id.equals(SubjectID.get(j))){  
                     String Marks;
                     String Answer;
                     int mark;
                     do{
                         System.out.print("Enter the marks(s/S To SKIP) for > "+subject.get(j).toUpperCase()+": ");
                         Answer = input.nextLine();
                         
                         if(Answer.equalsIgnoreCase("s")){
                             break;
                            }
                         
                         mark = Integer.parseInt(Answer);
                         Marks = String.valueOf(mark);
                         marks.set(j,Marks);
                         if(mark<0||mark>100){
                             System.out.println("ERROR.....ENTER NUMBER(0-100)\n");
                            }
                        } while(mark<0||mark>100);
                
                      Decision =true;
                      if(Answer.equalsIgnoreCase("s")){
                        
                         }
                    }
                 j++;
                }
             valid = true;  
            }
         catch(NumberFormatException e){
             System.out.println("SOMETHING WENT WRONG\n");
            }
        }  
     if(Decision){
         System.out.println("\nMARKS SUCCESSFULLY SAVED");
         }
    }

 
 
 
 
 
 
  public static void SearchStudent(){
      
     String id;
     
     do{
         System.out.print("Enter the student number:  ");
          id = input.nextLine();
        }while(id.isEmpty());
     
     // finding the name;
     int namesize =names.size();
      int i =0;
     boolean decision=false;
     boolean space =false;
     while(i<namesize){
       
         if(id.equals(ID.get(i))){
             System.out.println("__________________________________________________");
             System.out.println(surname.get(i).toUpperCase()+" "+names.get(i).toUpperCase());
             System.out.println("___________________________________________________\n\n");
             space=true;
             decision = true;
               }
         i++;
        }
     
     if(!decision){
         
         System.out.println("STUDENT NOT FOUND");
        }
     
     //FIND THE SUBJECT AND MARKS
     int subject_Size = SubjectID.size();
     int j =0;
     int marks_size =marks.size();
     
     while(j<subject_Size){
         
         if(id.equals(SubjectID.get(j))){
              
             System.out.println(subject.get(j).toUpperCase()+": "+marks.get(j));
            }
         j++;
        }
     if(space){
         System.out.println("\n");
        }
    
     }
  
 
 
  
  
  
  
  
  public static void update(){
      System.out.println("===============================================================================================================================================================================");
      System.out.println("UPDATING DETAILS");
      System.out.println("===============================================================================================================================================================================");
      
      String id;
      
      do{
         System.out.print("Enter the student number:  ");
         id =input.nextLine();
        }while(id.isEmpty());
      
      //unpadatin the names;
      int i =0;
      int size = names.size();
      boolean decision = false;
      while(i<size){
         
         if(id.equals(ID.get(i))){
             System.out.println("STUDENT NAME:         "+names.get(i).toUpperCase());
             System.out.println("STUDENT SURNAME:      "+surname.get(i).toUpperCase()+"\n\n");
             
             String choice;
             do{
                 System.out.print("Do you want to change the student details:(Y/N)..... ");
                 choice = input.nextLine();
                 if(!choice.equalsIgnoreCase("y")&&!choice.equalsIgnoreCase("N")&&!choice.isEmpty()){
                     System.out.println("ENTER (Y/y) FOR YES OR (N/n) FOR NO");
                    }
                }while(choice.isEmpty()||(!choice.equalsIgnoreCase("y")&&!choice.equalsIgnoreCase("N"))); 
             
             if(choice.equalsIgnoreCase("Y")){
                 String Student_Name;
                 do{
                     System.out.print("Enter the student name(s):  ");
                     Student_Name =input.nextLine();
                    }while(Student_Name. isEmpty());
                 String Student_Surname;
                 do{
                     System.out.print("Enter the student surname:   ");
                     Student_Surname = input.nextLine();
                   }while(Student_Surname.isEmpty()); 
                 names.set(i,Student_Name);
                 surname.set(i, Student_Surname);
                }
             decision = true;
            }
           i++;
        }
      
      if(decision){ System.out.println("DETAILS ARE UPDATED!!!!\n\n");}
          
      if(!decision){
         System.out.println("STUDENT NOT FOUND");
        }
      
      
     //UPDATING SUBJECTS AND MARKS
     
     int j=0;
     int Size =subject.size();
          
     while(j<Size){
         if(id.equals(SubjectID.get(j))){
             System.out.println("\n"+subject.get(j).toUpperCase()+"         "+marks.get(j)+"\n");
                     
             String Choice;
             do{
                 System.out.print("Do you want to update Subject:(Y/N).......   ");
                 Choice =input.nextLine();
                 if(!Choice.equalsIgnoreCase("y")&&!Choice.equalsIgnoreCase("n")&&!Choice.isEmpty()){
                     System.out.println("ENTER (Y/y) FOR YES OR (N/n) FOR NO");
                    }
                }while(Choice.isEmpty()||(!Choice.equalsIgnoreCase("y")&&!Choice.equalsIgnoreCase("n")));
             
             if (Choice.equalsIgnoreCase("y")){
                        
                 String Subject;
                 do{
                     System.out.print("Enter the name of  the subject:   ");
                     Subject = input.nextLine();
                    }while(Subject.isEmpty());
                 subject.set(j,Subject);
                } 
                     
             String mafia;
             do{
                 System.out.print("Do you want to update the student marks:(Y/N)...... ");
                 mafia =input.nextLine();
                 if(!mafia.equalsIgnoreCase("y")&&!mafia.equalsIgnoreCase("N")&&!mafia.isEmpty()){
                     System.out.println("ENTER (Y/y) FOR YES OR (N/n) FOR NO");
                    }
               }while(mafia.isEmpty()||(!mafia.equalsIgnoreCase("y")&&!mafia.equalsIgnoreCase("n")));
             
             if(mafia.equalsIgnoreCase("y")){
                 int Mark;
                 String mark;
                 String Answer;
                 boolean valid = false;
                         
                 while(!valid){
                     try{
                          do{
                             System.out.print("Enter the marks of  "+ subject.get(j).toUpperCase()+" : ");
                             Answer=input.nextLine();
                             Mark =Integer.parseInt(Answer);
                             mark = String.valueOf(Mark);
                             if(Mark<0||Mark>100){
                                 System.out.println("ERROR.....ENTER NUMBER(0-100)");
                                }
                            }while(Mark<0||Mark>100);
                            
                         marks.set(j,mark);
                         valid = true;
                        }              
                     catch(NumberFormatException e){
                         System.out.println("SOMETHING WENT WRONG");
                        }
                    }   
                }
            }     
            
         j++;
        }     
     if(decision){
         System.out.println("SUCESSEFULLY UPDATED\n");
        }
    }
 
  
  
  
  
  
 
 public static void Delete(){
     System.out.println("****************************************************************************************************************************************************************"); 
     System.out.println("DELETING STUDENT DETAILS");
     System.out.println("****************************************************************************************************************************************************************\n");
     String id;
     do{
         System.out.print("Enter the student number:   ");
         id =input.nextLine();
        } while(id.isEmpty());
     
    
     System.out.println("*****************************************************************************************************************************************************************");
     
     boolean deleted = true;
     boolean De_cide= false;
     boolean de_cide =true;
     // searching for names
     
     int z=0;
     int subjectSize = subject.size();
     int Name_Size=names.size();
     int i =0;
     while(i<names.size()){
         if(id.equals(ID.get(i))){
             System.out.println(names.get(i).toUpperCase()+" "+surname.get(i).toUpperCase()+"\n");
             De_cide =true;
             de_cide =false;
             
             boolean valid =false;
             String choice;
             do{
                 System.out.print("DO YOU WANT TO DELETE THE STUDENT: (Y/N):    ");
                 choice = input.nextLine();
                 if(!choice.equalsIgnoreCase("y")&&!choice.equalsIgnoreCase("n")&&!choice.isEmpty()){
                     System.out.println("ENTER (y/Y) FOR YES OR (n/N) FOR NO");
                    }
                }while(choice.isEmpty()||(!choice.equalsIgnoreCase("Y")&&!choice.equalsIgnoreCase("N")));
             
             
             
             z = 0;
             int First_Index =0;
             

             while(First_Index < SubjectID.size()){
                 if(id.equals(SubjectID.get(First_Index))){
                     z = First_Index;
                     break;
                    }
                 First_Index++;
                }
             
             
             
             
             if(choice.equalsIgnoreCase("y")){
                 deleted = false;
                 names.remove(i);
                 subject.remove(i);
                 ID.remove(i);
                }  
            } 
         i++;
        }
 
     
     
   
     
     
     
     if(!De_cide){
         System.out.println("STUDENT NOT FOUND");
        }
     
     if(!deleted){
         int j =0;
         
         while(j<subject.size()){
             
             if(id.equals(SubjectID.get(j))) {
                 subject.remove(j);
                 marks.remove(j);
                 SubjectID.remove(j);
                 marksID.remove(j);
                }
            }   
        }
     
     
     
     if(!de_cide){
         int k =z;
         
          String Choice;
         while(k<subject.size()){
             System.out.println("\nDELETE STUDENT SUBJECT(s) AND MARK(s):\n");
             if(id.equals(SubjectID.get(k))){
                 do{
                     System.out.println(subject.get(k).toUpperCase()+" :"+marks.get(k)+"\n");
                     System.out.print("Do you want to  delete student subject:(Y/N):   ");
                     Choice = input.nextLine();
                     if(!Choice.equalsIgnoreCase("y")&&!Choice.equalsIgnoreCase("N")&&!Choice.isEmpty()){
                         System.out.println("ENTER (y/Y) FOR YES OR (n/N) FOR NO");
                        }
                    }while(Choice.isEmpty()||(!Choice.equalsIgnoreCase("y")&&!Choice.equalsIgnoreCase("N")));
                 
                 if(Choice.equalsIgnoreCase("y")){
                     subject.remove(k);
                     marks.remove(k);
                     SubjectID.remove(k);
                     marksID.remove(k);
                    }else{k++;}
                }
             else {k++;}
            }
        }
    }

 
 
 


 
  public static void Report(){
     
     System.out.println("=====================================================================================================================================================================================================================================");
     System.out.println("LET THE FIRE BURN");
     System.out.println("CLASS REPORT:  ");
     System.out.println("=====================================================================================================================================================================================================================================");
     
     String status;
     int i =0;
     
     int subjectsize =subject.size();
     int namesize = names.size();
     
     
     
     
     
     
     while(i<namesize){
         System.out.println("NAME(s): "+names.get(i).toUpperCase()+"   SURNAME: "+surname.get(i).toUpperCase()+"   STUDENT NUMBER: "+ID.get(i));
         System.out.println("===================================================================================================================================================================================================================================");
         String id =ID.get(i);
         
         int average =0;
         int total=0;
         int k =0;
         int j=0;
         
         while(k<subjectsize){
             int Marks =-1;
             int mark;
             try{
                 Marks =Integer.parseInt(marks.get(k));
                 mark =Integer.parseInt(marks.get(k));
                }
             catch(NumberFormatException e){
                  mark=0;   
                 }
             
             if(id.equals(SubjectID.get(k))){
                 if(Marks>=50){
                     status = "PASS";  
                    }
                 else if(Marks==-1){
                     status="WAITING";
                    }
                 else{status ="FAIL";}
                 
                 System.out.println(subject.get(k).toUpperCase()+":   "+"            STATUS:  "+status +"    "+marks.get(k)+"\n");
                 j++;
                  total = total+mark;
                }
            
             k++;
            }
         i++;
         try{
              average =total/j;
            } 
         catch(ArithmeticException e){
              average =0;  
            }
         System.out.println("====================================================================================================================================================================================================================================");
         System.out.println("Average mark: "+ average);
         System.out.println("=====================================================================================================================================================================================================================================");
        }
    }
  
  
  
  
  
  
 public  static void exit(){
     System.out.print("GOOD BYE");
     System.exit(0);
    }

 
 
 
 
 
 
 
  public static void launch(){
     while(true){
      
  
         String choice = DisplayMain();
         
         if(choice.equals("1")){
             
             Register();
             
             System.out.print("Enter (6) to exit or any key to return to menu: ");
             String a = input.nextLine();
             if(a.equals(6)){
                 break;
                }else{continue;} 
            }
        
          
         if (choice.equals("2")){
             
             RecordMarks();
             
             System.out.print("Enter (6) to exit or any key to return to menu: ");
             String a = input.nextLine();
             if(a.equals("6")){
                 break;
                }else{continue;}  
            }
      
         
         
         if(choice.equals("3")){
             
             SearchStudent();
             
             System.out.print("Enter (6) to exit or any key to return to menu: ");
             String a = input.nextLine();
             if(a.equals("6")){
                 exit();
                }else{continue;} 
            }
         
         
         
         if(choice.equals("4")){
             update();
              System.out.print("Enter (6) to exit or any key to return to menu: ");
             String a = input.nextLine();
             if(a.equals(6)){
                 exit();
                }else{continue;} 
            }   
                 
                 
         if(choice.equals("5")){
             Delete();
             
                     
              System.out.print("Enter (6) to exit or any key to return to menu: ");
             String a = input.nextLine();
             if(a.equals("6")){
                 exit();
                }else{continue;} 
            }     
                 
          
          if(choice.equals("6")){
              Report();
              System.out.print("Enter (6) to exit or any key to return to menu: ");
             String a = input.nextLine();
             if(a.equals("6")){
                 exit();
                }else{continue;}
            } 
         if(choice.equals("7")){
             exit();
             
            } 
         
         else{System.out.println("Enter the correct key");}
        }
    }
}
