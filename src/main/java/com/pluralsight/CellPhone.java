package com.pluralsight;

public class CellPhone {
    private int serial_number;
    private String model;
    private String carrier;
    private String phone_number;
    private String owner;

    public CellPhone() {
        serial_number = 0;
        model = "";
        carrier = "";
        phone_number = "";
        owner = "";
    }

    public CellPhone (int serial_number, String model, String carrier, String phone_number, String owner) {
        this.serial_number = serial_number;
        this.model = model;
        this.carrier = carrier;
        this.phone_number = phone_number;
        this.owner = owner;
    }

    public int get_serial_number() {
        return this.serial_number;
    }

    public void set_serial_number(int new_serial_number) {
        this.serial_number = new_serial_number;
    }

    public String get_model() {
        return this.model;
    }

    public void set_model(String model) {
        this.model = model;
    }

    public String get_carrier() {
        return this.carrier;
    }

    public void set_carrier(String carrier) {
        this.carrier = carrier;
    }

    public String get_phone_number() {
        return this.phone_number;
    }

    public void set_phone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String get_owner() {
        return this.owner;
    }

    public void set_owner(String owner) {
        this.owner = owner;
    }

    public void dial(String phone_number_to_call) {
        System.out.println(owner + "'s Phone (" + phone_number + ") is calling " + phone_number_to_call);
        System.out.println("Ring!");
        System.out.println("Ring!");
        System.out.println("Ring!");
    }
    public void dial(CellPhone phone){
        dial(phone.get_phone_number());
    }
}