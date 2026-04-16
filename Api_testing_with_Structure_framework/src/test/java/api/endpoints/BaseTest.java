package api.endpoints;

import api.utilities.ConfigReader;

public class BaseTest {
	protected static String str_token = ConfigReader.getproperties("Tokens");
	protected static String str_session = ConfigReader.getproperties("sessioncookiess");


}
