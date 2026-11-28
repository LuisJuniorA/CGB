package cgb.transfert;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.fasterxml.jackson.databind.ObjectMapper;

import cgb.transfert.Dto.VirementDTO;
import cgb.transfert.Dto.AccountDTO;
import cgb.transfert.Dto.LotDTO;

@SpringBootTest
@AutoConfigureMockMvc

//@WebMvcTest(TransferController.class)
@WithMockUser(username = "user")
public class LotControllerTest {

	@Autowired
	private MockMvc mockMvc;
	
	@Test
	public void createLotTest_Success() throws Exception {
		VirementDTO virement = new VirementDTO();
		virement.setAmount(10.0);
		virement.setDescription("Test du virement");
		virement.setDestinationAccount(new AccountDTO("AD1200012030200359100100"));
		LotDTO lot = new LotDTO();
		lot.setAccount("FR7630006000011234567890189");
		ArrayList<VirementDTO> list = new ArrayList<VirementDTO>();
		list.add(virement);
		lot.setVirements(list);
	
		mockMvc.perform(post("/api/lot").contentType(MediaType.APPLICATION_JSON).content(asJsonString(lot)))
				.andExpect(status().isOk())
				.andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(MockMvcResultMatchers.jsonPath("$.id").exists());
	}
	
	@Test
	public void createLotSameAccountTest_Failure() throws Exception {
		VirementDTO virement = new VirementDTO();
		virement.setAmount(10.0);
		virement.setDescription("Test du virement");
		virement.setDestinationAccount(new AccountDTO("FR7630006000011234567890189"));
		LotDTO lot = new LotDTO();
		lot.setAccount("FR7630006000011234567890189");
		ArrayList<VirementDTO> list = new ArrayList<VirementDTO>();
		list.add(virement);
		lot.setVirements(list);
	
		mockMvc.perform(post("/api/lot").contentType(MediaType.APPLICATION_JSON).content(asJsonString(lot)))
				.andExpect(status().isOk())
				.andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(MockMvcResultMatchers.jsonPath("$.id").exists())
				.andExpect(MockMvcResultMatchers.jsonPath("$.virements[0].etat").value("FAILED"));
	}
	
	@Test
	public void createLotAmountNegativeTest_Failure() throws Exception {
		VirementDTO virement = new VirementDTO();
		virement.setAmount(-10.0);
		virement.setDescription("Test du virement");
		virement.setDestinationAccount(new AccountDTO("AD1200012030200359100100"));
		LotDTO lot = new LotDTO();
		lot.setAccount("FR7630006000011234567890189");
		ArrayList<VirementDTO> list = new ArrayList<VirementDTO>();
		list.add(virement);
		lot.setVirements(list);
	
		mockMvc.perform(post("/api/lot").contentType(MediaType.APPLICATION_JSON).content(asJsonString(lot)))
				.andExpect(status().isOk())
				.andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(MockMvcResultMatchers.jsonPath("$.id").exists())
				.andExpect(MockMvcResultMatchers.jsonPath("$.virements[0].etat").value("FAILED"));
	}
	
	@Test
	public void createLotAmountInsufficientTest_Failure() throws Exception {
		VirementDTO virement = new VirementDTO();
		virement.setAmount(1000000.0);
		virement.setDescription("Test du virement");
		virement.setDestinationAccount(new AccountDTO("AD1200012030200359100100"));
		LotDTO lot = new LotDTO();
		lot.setAccount("FR7630006000011234567890189");
		ArrayList<VirementDTO> list = new ArrayList<VirementDTO>();
		list.add(virement);
		lot.setVirements(list);
	
		mockMvc.perform(post("/api/lot").contentType(MediaType.APPLICATION_JSON).content(asJsonString(lot)))
				.andExpect(status().isOk())
				.andExpect(MockMvcResultMatchers.content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(MockMvcResultMatchers.jsonPath("$.id").exists())
				.andExpect(MockMvcResultMatchers.jsonPath("$.virements[0].etat").value("FAILED"));
	}
	
	public static String asJsonString(final Object obj) {
		try {
			return new ObjectMapper().findAndRegisterModules().writeValueAsString(obj);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}