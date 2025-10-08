package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CellPhone my_phone = new CellPhone();

        System.out.print("What is the serial number?: ");
        int serial_number = scanner.nextInt();
        scanner.nextLine();

        my_phone.set_serial_number(serial_number);

        //model
        System.out.print("What is the model?: ");
        String model = scanner.nextLine();

        my_phone.set_model(model);

        //carrier
        System.out.print("What is the carrier?: ");
        String carrier = scanner.nextLine();

        my_phone.set_carrier(carrier);

        //phoner number
        System.out.print("What is the phone number?: ");
        String phone_number = scanner.nextLine();

        my_phone.set_phone_number(phone_number);

        //owner
        System.out.print("What is the owner?: ");
        String owner = scanner.nextLine();

        my_phone.set_owner(owner);


        //display it:
        display(my_phone);

        my_phone.dial("333-333-3333");

        CellPhone your_phone = new CellPhone(12345, "iphone 15 pro", "verizon", "222-222-2222", "Alessia");

        my_phone.dial(your_phone);
        your_phone.dial(my_phone);
    }

    private static void display (CellPhone phone) {
        System.out.println("--------");
        System.out.println("Cell Phone [Serial number:" + phone.get_serial_number() + "]");
        System.out.println("  Owner: " + phone.get_owner());
        System.out.println("  Model: " + phone.get_model());
        System.out.println("  Number: " + phone.get_phone_number());
    }
}