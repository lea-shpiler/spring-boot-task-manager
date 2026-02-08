package com.example.taskmanager;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.Scanner; 

@SpringBootApplication
public class TaskManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskManagerApplication.class, args);
       
    }

    @Bean
    public CommandLineRunner demo(TaskService taskService) {
    	
    	return args -> {
    		 openHomePage();
    	    Scanner scanner = new Scanner(System.in); 
    	    boolean run = true;

    	    System.out.println("--- ברוכה הבאה למנהל המשימות האינטראקטיבי! ---");

    	    while (run) {
    	        System.out.println("\nבחרי פעולה: 1-הוספה, 2-הצגה, 3-סימון כהושלם, 4-מחיקה, 5-יציאה");
    	        String choice = scanner.nextLine(); 

    	        switch (choice) {
    	            case "1":
    	                System.out.print("שם המשימה: ");
    	                String name = scanner.nextLine();
    	                System.out.print("תיאור: ");
    	                String desc = scanner.nextLine();
    	                taskService.addTask(name, desc);
    	                System.out.println("המשימה נוספה!");
    	                break;
    	            case "2":
    	                System.out.println("רשימת המשימות:");
    	                taskService.getAllTasks().forEach(System.out::println);
    	                break;
    	            case "3":
    	                System.out.print("הזיני ID של משימה לסימון כהושלמה: ");
    	                Long idDone = Long.parseLong(scanner.nextLine());
    	                if (taskService.markTaskAsCompleted(idDone)) {
    	                    System.out.println("המשימה עודכנה בהצלחה!");
    	                } else {
    	                    System.out.println("שגיאה: משימה עם מזהה " + idDone + " לא נמצאה!");  
    	                }
    	                break;
    	            case "4":
    	                System.out.print("הזיני ID של משימה למחיקה: ");
    	                Long idDel = Long.parseLong(scanner.nextLine());
    	                if (taskService.deleteTask(idDel)) {
    	                    System.out.println("המשימה נמחקה בהצלחה!");
    	                } else {
    	                    System.out.println("שגיאה: משימה עם מזהה " + idDel + " לא נמצאה!");
    	                }
    	                break;
    	            case "5":
    	                run = false;
    	                System.out.println("יוצא מהמערכת...");
    	                break;
    	            default:
    	                System.out.println("אופס! בחירה לא חוקית.");
    	        }
    	    }
    	    scanner.close(); 
    	};
    }
    private static void openHomePage() {
        String url = "http://localhost:8081";
        if (java.awt.Desktop.isDesktopSupported()) {
            java.awt.Desktop desktop = java.awt.Desktop.getDesktop();
            try {
                desktop.browse(new java.net.URI(url));
            } catch (Exception e) {
                System.out.println("שגיאה בפתיחת הדפדפן: " + e.getMessage());
            }
        } else {
           
            Runtime runtime = Runtime.getRuntime();
            try {
                new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", url).start();
            } catch (Exception e) {
                System.out.println("לא ניתן לפתוח דפדפן אוטומטית.");
            }
        }
    }
    
}