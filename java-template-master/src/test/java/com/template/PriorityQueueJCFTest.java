package com.template;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.PriorityQueue;

public class PriorityQueueJCFTest {

    @Test
    public void testJCFPriorityOrder() {
        PriorityQueue<Paciente> pq = new PriorityQueue<>();
        
        pq.add(new Paciente("Lamine Yamal", "Esguince", "B"));
        pq.add(new Paciente("Erling Haaland", "Fractura", "A"));
        pq.add(new Paciente("Lionel Messi", "Tobillo", "C"));

        // El primer poll() debe de retornar al de prioridad A
        assertEquals("A", pq.poll().getPrioridad());
        // El segundo debe de ser B
        assertEquals("B", pq.poll().getPrioridad());
        // El tercero debe de ser C
        assertEquals("C", pq.poll().getPrioridad());
    }
}