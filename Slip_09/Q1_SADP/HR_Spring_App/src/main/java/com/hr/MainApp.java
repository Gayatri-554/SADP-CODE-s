package com.hr;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        // Spring IoC container reads beans.xml and creates / wires the beans
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml")) {

            HRService hr = context.getBean("hrService", HRService.class);

            System.out.println("========== HR APPLICATION (Spring Framework) ==========");
            System.out.println("\nAll employees:");
            hr.displayAll();
            System.out.printf("%nTotal salary payout : %.2f%n", hr.totalSalary());

            System.out.println("\nGiving 10% raise to employee 102...");
            hr.raiseSalary(102, 10);
            System.out.println(hr.findById(102));

            System.out.printf("%nTotal salary payout : %.2f%n", hr.totalSalary());
        }
    }
}
