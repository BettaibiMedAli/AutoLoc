package tn.epsrit.autoloc.domain.enums;

public enum StatutReservation {
    EN_ATTENTE, CONFIRMEE, ANNULEE, TERMINEE;

    /** EN_ATTENTE -> CONFIRMEE/ANNULEE ; CONFIRMEE -> TERMINEE/ANNULEE ; ANNULEE et TERMINEE sont finals. */
    public boolean autoriseTransitionVers(StatutReservation cible) {
        return switch (this) {
            case EN_ATTENTE -> cible == CONFIRMEE || cible == ANNULEE;
            case CONFIRMEE -> cible == TERMINEE || cible == ANNULEE;
            case ANNULEE, TERMINEE -> false;
        };
    }
}