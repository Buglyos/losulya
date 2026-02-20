/*
* File: solution.java
* Author:Buglyos Attila
* Copyright: 2026, Buglyos Attila
* Group: Szoft II/E
* Date: 2026-02-19
* Github: https://github.com/Buglyos/
* Licenc: MIT
*/
package com.example;

import java.util.Scanner;

public class Solution {

    public static void futtatas() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Add meg a ló mellkasának kerületét (cm): ");
        double mellkasKerulet = sc.nextDouble();

        System.out.print("Add meg a ló hosszát (cm): ");
        double hossz = sc.nextDouble();

        double loSulya = (mellkasKerulet * mellkasKerulet * hossz) / 11877;

        System.out.printf("A ló becsült súlya: %.2f kg%n", loSulya);

        sc.close();
    }
}
