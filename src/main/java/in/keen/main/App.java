package in.keen.main;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


import in.keen.DAO.UserDAO;
import in.keen.Entity.User;
import in.keen.resources.SpringConfigFile;

public class App {
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Press 1 to insert, 2 to update, 3 delete, 4 an id , 5 all data");
			int op = sc.nextInt();
			sc.nextLine();

			ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);
			UserDAO dao = context.getBean(UserDAO.class);

			if (op == 1) {
				// Insert
				System.out.println("You have chosen to insert data :");
				System.out.print("Enter name : ");
				String name = sc.nextLine();
				System.out.print("Enter email : ");
				String email = sc.nextLine();
				System.out.print("Enter password : ");
				String password = sc.nextLine();

				User user = new User();
				user.setName(name);
				user.setEmail(email);
				user.setPassword(password);

				int insert = dao.insertUser(user);
				if (insert > 0) {
					System.out.print("Data Inserted");
				} else {
					System.out.print("Data not inserted!");
				}
			} else if (op == 2) {
				// Update
				System.out.print("Enter id :");
				int id = sc.nextInt();
				sc.nextLine();
				
				User user = dao.getUserById(id);
				
				if(user != null) {
					System.out.println("Current Name :" + user.getName());
					System.out.print("Enter new name (or enter to skip) :");
					String newName = sc.nextLine();
					if(!newName.isEmpty()) user.setName(newName);
					
					System.out.println("Current Email :" + user.getEmail());
					System.out.print("Enter new email (or enter to skip) :");
					String newEmail = sc.nextLine();
					if(!newEmail.isEmpty()) user.setEmail(newEmail);
					
					System.out.println("Current Password :" + user.getPassword());
					System.out.print("Enter new password (or enter to skip) :");
					String newPassword = sc.nextLine();
					if(!newPassword.isEmpty()) user.setPassword(newPassword);
					
					dao.updateUser(user);
					System.out.print("Data updated!");
				}else {
					System.out.print("User does not exist!");
				}
			} else if (op == 3) {
				// Delete
				System.out.print("Enter id :");
				int id = sc.nextInt();
				
				dao.deleteUser(id);
				System.out.print("Data deleted!");
			} else if (op == 4) {
				// View an id
				System.out.print("Enter id : ");
				int id = sc.nextInt();
				sc.nextLine();
				
				User user = dao.getUserById(id);
				if(user != null) {
					System.out.println("Name :" + user.getName());
					System.out.println("Email :" + user.getEmail());
					System.out.println("Password :" + user.getPassword());
				}else {
					System.out.print("User does not exist");
				}
			} else if (op == 5) {
				// View all data
				List<User> list = dao.getAllUser();
				
				if(list != null && !list.isEmpty()) {
					for(User u : list) {
						System.out.println("Id :" + u.getId());
						System.out.println("Name :" + u.getName());
						System.out.println("Email :" + u.getEmail());
						System.out.println("Password :" + u.getPassword());
						System.out.println("-----------------------------------");
					}
				}
			} else {
				System.out.println("Choose a vaild option.");
			}
		}
	}
}
