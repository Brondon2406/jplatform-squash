package co.kozao.jcmsplugin.squashtm.model.squashimport;

/**
 * @author Severin Kengne
 */
public class ImportSquashTmRequirement {

    private String reference;
    private String name;
    private int rowNumber;

    public ImportSquashTmRequirement() {
    }

    public ImportSquashTmRequirement(String reference, String name) {
        this.reference = reference;
        this.name = name;
    }
    
    public int getRowNumber() {
        return rowNumber;
    }

    public void setRowNumber(int rowNumber) {
        this.rowNumber = rowNumber;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
};
