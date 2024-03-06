package com.odc.aws_learning.app.constante;

public class Enumeration {
    public enum ORDER_STATUT {
        Traitement("Traitement"),
        Valide("Valide"),
        Annule("Annule");
        private final String desc;

        ORDER_STATUT(String desc) {
            this.desc = desc;
        }

        public String getDesc() {
            return desc;
        }
    }


}
