package src;

import java.util.logging.Logger;

class MyClass {

    Logger logger = Logger.getLogger(getClass().getName());

    public void doSomething() {
        // ...
        logger.info("My Message"); // Compliant, output via logger
        // ...
    }
}

public class Relacionais {
    private static final Logger logger = Logger.getLogger(Relacionais.class.getName());

    public static void main(String[] args) {

        int n1 = 12;
        int n2 = 22;
        if (n1 > n2) {
            logger.info("N1 e maior que N2");
        } else if (n1 < n2) {
            logger.info("N2 e maior que N1");}
            else if (n1 <= n2) {
            logger.info("n1 e diferente de n2") ;
        } else {
            logger.info("N1 e igual a N2");
        }  
    }
}
