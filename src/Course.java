import java.util.ArrayList;
import java.util.List;

public class Course {
  enum EtatCourse {
    INSCRIPTIONS_OUVERTES,
    EN_COURS,
    TERMINEE
  }

  private final List<Participant> inscrits = new ArrayList<Participant>();
  private List<Participant> classement = null;
  private final Categorie categorie;
  private EtatCourse etat;

  public Course(Categorie categorie) {
    this.categorie = categorie;
    this.etat = EtatCourse.INSCRIPTIONS_OUVERTES;
  }

  public Categorie getCategorie() {
    return categorie;
  }

  public Iterable<Participant> getInscrits() {
    return inscrits;
  }

  public Iterable<Participant> getClassement() {
    return classement;
  }

  public EtatCourse getEtat() {
    return etat;
  }

  public boolean estTerminee() {
    return etat == EtatCourse.TERMINEE;
  }

  public boolean estEnCours() {
    return etat == EtatCourse.EN_COURS;
  }

  public boolean estOuverteAuxInscriptions() {
    return etat == EtatCourse.INSCRIPTIONS_OUVERTES;
  }

  public Participant getGagnant() {
    if (!estEnCours() && !estTerminee())
      throw new IllegalStateException("La course n'as pas commencée");
    if (classement == null || classement.size() == 0)
      throw new IllegalStateException("Aucun participant n'est encore arrivé");
    return classement.get(0);
  }

  public void inscrire(Participant participant) {
    if (etat != EtatCourse.INSCRIPTIONS_OUVERTES) {
      throw new IllegalStateException("Inscriptions fermées, la course est commencée");
    } else if (inscrits.contains(participant)) {
      throw new IllegalArgumentException("Le/La participant-e est déjà inscrit-e");
    }
    inscrits.add(participant);
  }

  public void demarrer() {
    if (etat == EtatCourse.EN_COURS) {
      throw new IllegalStateException("La course est déjà démarrée");
    } else if (etat == EtatCourse.TERMINEE) {
      throw new IllegalStateException("La course est déjà terminée");
    }
    etat = EtatCourse.EN_COURS;
    classement = new ArrayList<>();
  }

  public void passerLaLigneDArrivee(Participant participant) {
    if (etat == EtatCourse.INSCRIPTIONS_OUVERTES || etat != EtatCourse.EN_COURS) {
      throw new IllegalStateException("La course n'a pas démarré, inscriptions en cours");
    } else if (!inscrits.contains(participant)) {
      throw new IllegalArgumentException("Le/La participant-e n'est pas inscrit-e");
    } else if (classement.contains(participant)) {
      throw new IllegalArgumentException("Le/La participant-e est déjà arrivé-e");
    }
    classement.add(participant);
    if (classement.size() == inscrits.size()) {
      etat = EtatCourse.TERMINEE;
    }
  }
}
