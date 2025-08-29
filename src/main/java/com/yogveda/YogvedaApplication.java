package com.yogveda;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;

import com.yogveda.model.YogaPose;
import com.yogveda.service.YogaPoseService;

@SpringBootApplication
public class YogvedaApplication implements CommandLineRunner{
	    @Autowired
	    private YogaPoseService service;   // <-- inject your service here

	    public static void main(String[] args) {
	        SpringApplication.run(YogvedaApplication.class, args);
	    }
	    @Override
	    public void run(String... args) throws Exception {
	        Scanner scanner = new Scanner(System.in);

	        YogaPose pose = new YogaPose();

	        System.out.print("Enter Yoga Pose Name: ");
	        pose.setName(scanner.nextLine());

	        System.out.print("Enter Description: ");
	        pose.setDescription(scanner.nextLine());

	        System.out.print("Enter Benefits: ");
	        pose.setBenefits(scanner.nextLine());

	        System.out.print("Enter Difficulty (Easy/Medium/Hard): ");
	        pose.setDifficulty(scanner.nextLine());

	        System.out.print("Enter Duration (in minutes, only number): ");
	        String durationStr = scanner.nextLine();
	        int duration = 0;

	        try {
	            duration = Integer.parseInt(durationStr.trim());
	        } catch (NumberFormatException e) {
	            System.out.println("⚠️ Invalid number! Defaulting to 0.");
	        }
	        pose.setDuration(duration);

	        System.out.print("Enter Image URL (optional): ");
	        pose.setImageUrl(scanner.nextLine());

	        //Call the injected service bean, not class
	        service.create(pose);

	        System.out.println("✅ Yoga Pose saved successfully!");
	    }
}
