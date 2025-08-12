package com.example;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        MaquinaCafe cafe1 = new MaquinaCafe();
        MaquinaCafe cafe2 = new MaquinaCafe("Ethiopia", 70, 300, 8000, 7, LocalDate.of(2023, 5, 15));

        System.out.println(cafe1);
        System.out.println(cafe2);

        MaquinaMecatos mecatos1 = new MaquinaMecatos();
        MaquinaMecatos mecatos2 = new MaquinaMecatos("ChocoDelight", "chocolate", 3500, 120, LocalDate.now().plusMonths(3), true);

        System.out.println(mecatos1);
        System.out.println(mecatos2);

        Biblioteca libro1 = new Biblioteca();
        Biblioteca libro2 = new Biblioteca("Cien Años de Soledad", "Gabriel García Márquez", 417, "978-0307474728", LocalDate.of(1967, 6, 5), true);

        System.out.println(libro1);
        System.out.println(libro2);
    }
}
