package API_EndPoint;

import ConfigManager.ConfigManager;

public class LoginRoutes {

	 public static String getBaseUrl() {
	        return ConfigManager.get(getBaseUrl());//getProperty("api.base.url");
	    }

	    public static String loginEndpoint() {
	        return "/login";
	    }
	}