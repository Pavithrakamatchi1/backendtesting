package encryption;

import org.testng.annotations.Test;

public class EncryptionandDecryption {
	
	@Test
	public void encryptdecrypt() throws Exception {
		String privatekey="Ac03tEam@j!tu_#1";
		String data="pavithra";
		
		EncdecUtility ed=new EncdecUtility();
		System.out.println(ed.encrypt(data, privatekey));
		
		System.out.println(ed.decrypt("lMJpKVLfTcVwRWKuhW6hWQ==", privatekey));
	}

}