package com.datajpa.learning.modern;

import java.io.IOException;

/** Whole-session entry point. Each section can also run on its own. */
public class ModernJavaDemo {
    public static void main(String[] args) throws IOException {
        LambdaDemo.main(args);
        FunctionalInterfacesDemo.main(args);
        StreamDemo.main(args);
        OptionalDemo.main(args);
        DateTimeDemo.main(args);
        RecordsDemo.main(args);
    }
}
