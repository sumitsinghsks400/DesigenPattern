package org.spring.designpattern.javaCode.SOLIDPrinciples.ISP.GoodCode;


import org.spring.designpattern.javaCode.SOLIDPrinciples.ISP.BadCode.Document;

public class MultiPurposeMachine implements Printer,Scanner,Copier {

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
