package org.spring.designpattern.javaCode.SOLIDPrinciples.LSP.GoodCode;

public class WritableFile extends  ReadableFile implements Writable{
    @Override
    public void write() {
        System.out.println("Writing  to the file");
    }
}
