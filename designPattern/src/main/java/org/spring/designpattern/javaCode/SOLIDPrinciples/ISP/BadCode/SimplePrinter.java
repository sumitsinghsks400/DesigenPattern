package org.spring.designpattern.javaCode.SOLIDPrinciples.ISP.BadCode;

// might be not using  cop ()
public class SimplePrinter implements Machine{
    @Override
    public void print(Document doc) {
        System.out.println("printing Document ");
    }

    @Override
    public void scan(Document doc) {
        System.out.println("printing Document not supported ");

    }

    @Override
    public void copy(Document doc) {
        System.out.println("printing Document not supported ");

    }
}
