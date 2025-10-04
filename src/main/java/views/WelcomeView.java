package views;

import dao.UserDAO;
import model.User;
import service.GenerateOTP;
import service.SendOTPService;
import service.UserService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.SQLException;
import java.util.Scanner;

public class WelcomeView
{
    public void welcomeScreen()
    {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Welcome to the Application");
        System.out.println("Press 1 to LOGIN");
        System.out.println("Press 2 to SIGNUP");
        System.out.println("Press 0 to EXIT");
        int choice=0;
        try
        {
            choice=Integer.parseInt(br.readLine());
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        switch(choice)
        {
            case 1 -> login();
            case 2 -> signUp();
            case 3 -> System.exit(0);
        }
    }

    private void signUp()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the Name : ");
        String name= sc.nextLine();
        System.out.println("Enter the Mail : ");
        String email=sc.nextLine();
        String genOTP= GenerateOTP.getOTP();
        SendOTPService.sendOTP(email,genOTP);
        System.out.println("Enter the OTP");
        String otp= sc.nextLine();

        if(otp.equals(genOTP))
        {
            User user= new User(name,email);
            int resp= UserService.saveUser(user);
            switch(resp)
            {
                case 0 -> System.out.println("User registered");
                case 1 -> System.out.println("User Already Exists");
            }
        }
        else
        {
            System.out.println("Wrong OTP");
        }

    }

    private void login()
    {
      Scanner sc= new Scanner(System.in);
      System.out.println("Enter the Email :");
      String email=sc.nextLine();
      try
      {
        if(UserDAO.isExist(email))
        {
            String genOTP= GenerateOTP.getOTP();
            SendOTPService.sendOTP(email,genOTP);
            System.out.println("Enter the OTP");
            String otp= sc.nextLine();
            if(otp.equals(genOTP))
            {
               new UserView(email).home();
            }
            else
            {
                System.out.println("Wrong OTP");
            }
        }
        else {
            System.out.println("User Not Found");
        }
      }
      catch(SQLException e)
      {
        e.printStackTrace();
      }
    }
}
