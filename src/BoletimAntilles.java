package src;

import java.util.logging.Logger;

public class BoletimAntilles {
        private static final Logger logger = Logger.getLogger(BoletimAntilles.class.getName());
        
        public static void main(String[] args) {
                int mediaFinal = 10;
                if (mediaFinal<6) {
                    logger.info("REPROVADO!");
                } else if (mediaFinal==6) {
                    logger.info("RECUPERACAO");
                } else {
                    logger.info("APROVADO");
                }
        }
    }
