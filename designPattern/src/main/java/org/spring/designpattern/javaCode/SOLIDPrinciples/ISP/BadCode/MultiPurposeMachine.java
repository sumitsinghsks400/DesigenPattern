package org.spring.designpattern.javaCode.SOLIDPrinciples.ISP.BadCode;

public class MultiPurposeMachine implements Machine{

    @Override
    public void print(Document doc) {
        System.out.println("printing Document ");
    }

    @Override
    public void scan(Document doc) {
        System.out.println("Scan Document ");
    }

    @Override
    public void copy(Document doc) {
        System.out.println("Copy Document ");

    }
}
