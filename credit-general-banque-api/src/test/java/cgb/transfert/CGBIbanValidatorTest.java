package cgb.transfert;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import cgb.transfert.Exception.ExceptionInvalidIBAN;
import cgb.transfert.Exception.ExceptionInvalidIbanFormat;
import cgb.transfert.Exception.ExceptionInvalidUnCheckableIban;
import cgb.transfert.Utils.CGBIbanValidator;

@SpringBootTest
public class CGBIbanValidatorTest {

	@Test
	public void testIbanStructure_Success() throws ExceptionInvalidIBAN {
		assertTrue(CGBIbanValidator.getInstanceValidator().isIbanStructureValide("GB33BUKB20201555555555"));
	}
	
	@Test
	public void testIbanStructure_Failure() throws ExceptionInvalidIBAN {
		assertThrows(ExceptionInvalidIbanFormat.class, () -> CGBIbanValidator.getInstanceValidator().isIbanStructureValide("FRJESUISFAUX220245"));
	}
	
	@Test
	public void testIban_Success() throws ExceptionInvalidIBAN {
		assertTrue(CGBIbanValidator.getInstanceValidator().isIbanValide("GB33BUKB20201555555555"));
	}
	
	@Test
	public void testIban_Failure() throws ExceptionInvalidIBAN {
		assertThrows(ExceptionInvalidUnCheckableIban.class, () -> CGBIbanValidator.getInstanceValidator().isIbanValide("FRJESUISFAUX220245"));
	}
	
	@Test
	public void testIbanCodePays_Success() throws ExceptionInvalidIBAN {
		assertEquals("GB", CGBIbanValidator.getInstanceValidator().getCodePays("GB33BUKB20201555555555"));
	}
	
	@Test
	public void testIbanCodePays_Failure() {
		assertThrows(ExceptionInvalidIbanFormat.class, () -> CGBIbanValidator.getInstanceValidator().getCodePays("FRJESUISFAUX220245"));
	}
	
	@Test
	public void testIbanControlNumber_Success() throws ExceptionInvalidIBAN {
		assertEquals("33", CGBIbanValidator.getInstanceValidator().getControlNumber("GB33BUKB20201555555555"));
	}
	
	@Test
	public void testIbanControlNumber_Failure() {
		assertThrows(ExceptionInvalidIbanFormat.class, () -> CGBIbanValidator.getInstanceValidator().getControlNumber("FRJESUISFAUX220245"));
	}
}
