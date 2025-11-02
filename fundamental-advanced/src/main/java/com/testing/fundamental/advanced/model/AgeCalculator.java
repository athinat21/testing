package com.testing.fundamental.advanced.model;

import java.time.LocalDate;
import java.time.Period;

public class AgeCalculator {

    public static int calculateAge(LocalDate birthDate){
        if (birthDate == null){
            throw new IllegalArgumentException("Nuk mund te" +
                    "jete bosh datelindja!");
        }
        return Period.between(birthDate,
                LocalDate.now()).getYears();
    }
}
