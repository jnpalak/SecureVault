package views;

import dao.DataDAO;
import model.Data;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class UserView
{
    private String email;
    UserView(String email)
    {
        this.email=email;
    }
    public void home()
    {
        do {
            System.out.println("Welcome"+this.email);
            System.out.println("Press 1 to show Hidden Files");
            System.out.println("Press 2 to Hide a new file");
            System.out.println("Press 3 to Unhide a file");
            System.out.println("Press 0 to exit");
            Scanner sc= new Scanner(System.in);
            int choice= Integer.parseInt(sc.nextLine());
            switch(choice)
            {
                case 1 ->
                {
                    try {
                        List<Data> files= DataDAO.getAllFiles(this.email);
                        System.out.println("ID------- FILE NAME");
                        for(Data file :files)
                        {
                            System.out.println(file.getId() + "------ "+file.getFilename());
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                }
                case 2 ->
                {
                    System.out.println("Enter the File Path");
                    String path=sc.nextLine();
                    File f= new File(path);
                    Data file = new Data(this.email,f.getName(),0,path);
                    try {
                        DataDAO.hideFile(file);
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                case 3 ->
                {
                    List<Data> files= null;
                    try {
                        files = DataDAO.getAllFiles(this.email);
                        System.out.println("ID------- FILE NAME");
                        for (Data file : files) {
                            System.out.println(file.getId() + "------ " + file.getFilename());
                        }
                        System.out.println("Enter the Id of the file to unhide");
                        int id = Integer.parseInt(sc.nextLine());
                        boolean isValidId = false;
                        for (Data file : files) {
                            if (file.getId() == id) {
                                isValidId = true;
                                break;
                            }
                        }
                        if (isValidId) {
                            DataDAO.unhide(id);
                        } else {
                            System.out.println("Wrong ID");
                        }
                    }
                    catch (SQLException e) {
                            throw new RuntimeException(e);
                        }
                    catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                case 0 ->
                {
                    System.exit(0);
                }
            }
        }while(true);

    }
}
