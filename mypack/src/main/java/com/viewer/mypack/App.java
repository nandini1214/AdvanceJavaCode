package com.viewer.mypack;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Addition add = new Addition();
        int res = add.Add(12, 13);
        Message msg = new Message();
        msg.show();
        System.out.println("Addition: "+res);
    }
}
