package genericUtilities;

	

	import javax.crypto.Cipher;
	import javax.crypto.spec.IvParameterSpec;
	import javax.crypto.spec.SecretKeySpec;
	import java.nio.charset.StandardCharsets;
	import java.util.Base64;

	public class EncdecUtility {

	    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";
	    private static final String IV = "4234567890123456"; // 16 bytes (demo only)

	    private static SecretKeySpec getKey(String secretKey) {
	        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
	        return new SecretKeySpec(keyBytes, "AES");
	    }

	    // Encrypt
	    public  String encrypt(String input, String secretKey) throws Exception {
	        Cipher cipher = Cipher.getInstance(ALGORITHM);
	        IvParameterSpec ivSpec =
	                new IvParameterSpec(IV.getBytes(StandardCharsets.UTF_8));

	        cipher.init(Cipher.ENCRYPT_MODE, getKey(secretKey), ivSpec);

	        byte[] encryptedBytes =
	                cipher.doFinal(input.getBytes(StandardCharsets.UTF_8));

	        return Base64.getEncoder().encodeToString(encryptedBytes);
	    }

	    // Decrypt
	    public  String decrypt(String input, String secretKey) throws Exception {
	        Cipher cipher = Cipher.getInstance(ALGORITHM);
	        IvParameterSpec ivSpec =
	                new IvParameterSpec(IV.getBytes(StandardCharsets.UTF_8));

	        cipher.init(Cipher.DECRYPT_MODE, getKey(secretKey), ivSpec);

	        byte[] decryptedBytes =
	                cipher.doFinal(Base64.getDecoder().decode(input));

	        return new String(decryptedBytes, StandardCharsets.UTF_8);
	    }
	}


