package org.spring.designpattern.javaCode.SOLIDPrinciples.ISP.GoodCode;


import org.spring.designpattern.javaCode.SOLIDPrinciples.ISP.BadCode.Document;

public class SimplePrinter implements Printer {
    @Override
    public void print(Document doc) {
        System.out.println("Print doc");
    }
}
