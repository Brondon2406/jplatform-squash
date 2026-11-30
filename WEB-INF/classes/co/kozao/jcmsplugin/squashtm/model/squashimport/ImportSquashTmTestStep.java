package co.kozao.jcmsplugin.squashtm.model.squashimport;

/**
 * @author Severin Kengne
 */
public class ImportSquashTmTestStep {

	private String action;
	private String expectedResult;
	private int rowNumber;

	public ImportSquashTmTestStep() {
	}

	public ImportSquashTmTestStep(String action, String expectedResult) {
		this.action = action;
		this.expectedResult = expectedResult;
	}

	public int getRowNumber() {
		return rowNumber;
	}

	public void setRowNumber(int rowNumber) {
		this.rowNumber = rowNumber;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getExpectedResult() {
		return expectedResult;
	}

	public void setExpectedResult(String expectedResult) {
		this.expectedResult = expectedResult;
	}
}