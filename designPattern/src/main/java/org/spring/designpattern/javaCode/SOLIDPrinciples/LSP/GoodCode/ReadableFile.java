package org.spring.designpattern.javaCode.SOLIDPrinciples.LSP.GoodCode;

import java.lang.Readable;

public class ReadableFile implements Readable {

    public void read(){
        System.out.println("read from a file");
    }
}
