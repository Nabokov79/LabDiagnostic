package ru.nabokovsg.referencebooks.enums;

public enum QualityAssessment {

    THICKNESS("по остаточной толщине"),
    PARAMETER("по одному параметру"),
    PARAMETERS("по всем параметрам"),
    UNACCEPTABLE("не допустим"),
    NOT_ASSESS("без оценки качества");
    public final String label;

    QualityAssessment(String label) {
        this.label = label;
    }
}