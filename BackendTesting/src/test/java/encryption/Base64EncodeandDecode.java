package encryption;

import java.util.Base64;

import org.testng.annotations.Test;

public class Base64EncodeandDecode {
	@Test
	
	public void encodeanddecode() {
		String encodedata=new String(Base64.getEncoder().encode("rmgyantra:rmgy@9999".getBytes()));
		System.out.println(encodedata);
		
		String decodedata=new String(Base64.getDecoder().decode(encodedata.getBytes()));
		System.out.println(decodedata);

	}

}
