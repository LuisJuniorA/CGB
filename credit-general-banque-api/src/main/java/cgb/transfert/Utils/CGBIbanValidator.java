package cgb.transfert.Utils;

import java.util.regex.Pattern;

import org.apache.commons.validator.routines.IBANValidator;

import cgb.transfert.Exception.ExceptionInvalidIBAN;
import cgb.transfert.Exception.ExceptionInvalidIbanFormat;
import cgb.transfert.Exception.ExceptionInvalidUnCheckableIban;

public class CGBIbanValidator {
	private static CGBIbanValidator instance;

	private CGBIbanValidator() {

	}

	public static CGBIbanValidator getInstanceValidator() {
		if (instance == null) {
			instance = new CGBIbanValidator();
		}
		return instance;

	}

	public boolean isIbanStructureValide(String iban) throws ExceptionInvalidIBAN {
		if (Pattern.matches("^(FR\\d{25}|(?!FR)[A-Z]{2}[A-Z0-9]{10,30})$", iban)) {
			return true;
		} else {
			throw new ExceptionInvalidIbanFormat("Structure Invalide");
		}

	}

	public boolean isIbanValide(String iban) throws ExceptionInvalidIBAN {
		if (IBANValidator.getInstance().isValid(iban)) {
			return true;
		} else {
			throw new ExceptionInvalidUnCheckableIban("Iban Invalide");
		}
	}

	public String getCodePays(String iban) throws ExceptionInvalidIBAN {
		if (isIbanStructureValide(iban)) {
			return String.format("%s%s", iban.charAt(0), iban.charAt(1));
		} else {
			throw new ExceptionInvalidIbanFormat("Code Pays non conforme");
		}
	}

	public String getControlNumber(String iban) throws ExceptionInvalidIBAN {
		if (isIbanStructureValide(iban)) {
			return String.format("%s%s", iban.charAt(2), iban.charAt(3));
		} else {
			throw new ExceptionInvalidIbanFormat("Chiffre de contrôle non conforme");
		}
	}

	public String getBban(String iban) throws ExceptionInvalidIBAN {
		if (isIbanStructureValide(iban)) {
			return iban.substring(4, iban.length());
		} else {
			throw new ExceptionInvalidIbanFormat("BBAN non conforme");
		}
	}
}
