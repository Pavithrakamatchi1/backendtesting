package datamocking;

import org.mockito.Mockito;

class PANCard {
	public  String isvalid(String panCard) {
    if(panCard.matches("[A-Z]{5}[0-9]{4}[A-Z]")==true) {
    	return "is valid pan";
    }else {
    	return "is invalid pan";

    }
          }
	public static PANCard getMockObject() {
		PANCard mocobj= Mockito.mock(PANCard.class);
		Mockito.when(mocobj.isvalid("ABCDE1234A")).thenReturn("valid PAN card");
		Mockito.when(mocobj.isvalid("ABCDE1234B")).thenReturn("valid PAN card");
        Mockito.when(mocobj.isvalid("ABCDE1234")).thenReturn("invalid PAN card");

		return mocobj;
	}
public static  class Pancard {

	public static void main(String[] args) {
		PANCard obj= PANCard.getMockObject();
		System.out.println(obj.isvalid("ABCDE1234A"));

			
			
		}
	}

}
