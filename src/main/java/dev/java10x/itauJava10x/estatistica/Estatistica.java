package dev.java10x.itauJava10x.estatistica;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Estatistica {

    private long count;
    private double sum;
    private double avg;
    private double min;
    private double max;

}
