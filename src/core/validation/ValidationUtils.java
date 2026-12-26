package core.validation;

import core.exceptions.NoteInvalideException;

/**
 * Validations communes des regles metier de CampusConnect.
 *
 * @author KoagneD
 */
public final class ValidationUtils {

    private ValidationUtils() {
        throw new UnsupportedOperationException("Classe utilitaire, non instanciable.");
    }

    /**
     * Verifie qu'une note est dans l'intervalle [0, 20].
     *
     * @throws NoteInvalideException si la note est hors de l'intervalle
     */
    public static void validerNote(double note) throws NoteInvalideException {
        if (!(note >= 0 && note <= 20)) {
            throw new NoteInvalideException(
                "Erreur de saisie : La note (" + note + ") doit etre comprise entre 0 et 20");
        }
    }

    /**
     * Verifie qu'un coefficient est un nombre strictement positif.
     *
     * @throws NoteInvalideException si le coefficient est nul, negatif ou non fini
     */
    public static void validerCoefficient(double coefficient) throws NoteInvalideException {
        if (!(coefficient > 0) || Double.isInfinite(coefficient)) {
            throw new NoteInvalideException(
                "Erreur de saisie : Le coefficient (" + coefficient + ") doit etre strictement positif");
        }
    }

    /** Valide une note et son coefficient en une seule operation. */
    public static void validerNoteEtCoefficient(double note, double coefficient)
            throws NoteInvalideException {
        validerNote(note);
        validerCoefficient(coefficient);
    }
}
