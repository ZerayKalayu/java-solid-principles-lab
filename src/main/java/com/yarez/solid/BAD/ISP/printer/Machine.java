package com.yarez.solid.BAD.ISP.printer;

/** VIOLATES ISP: a simple printer is forced to depend on scan() and fax(). */
public interface Machine {
    void print(String doc);
    void scan(String doc);
    void fax(String doc);
}
