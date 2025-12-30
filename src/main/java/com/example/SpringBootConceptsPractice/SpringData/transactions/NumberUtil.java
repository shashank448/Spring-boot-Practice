package com.example.SpringBootConceptsPractice.SpringData.transactions;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class NumberUtil {

    @Autowired
    private NumberRepository numberRepository;


    @Transactional
    public void transfer(int k, Long id1, Long id2){
        Number num1 = numberRepository.findById(id1).get();
        Number num2 = numberRepository.findById(id2).get();

        num1.setValue(num1.getValue() - k);
        numberRepository.save(num1);

        if(true) {
            throw new RuntimeException("Simulated failure during transfer");
        }

        num2.setValue(num2.getValue() + k);
        numberRepository.save(num2);
    }
}
