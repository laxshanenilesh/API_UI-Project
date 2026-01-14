package Utils;

import org.json.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;



public class JSONReader {
	
	 public static JSONObject readJSON(String filePath) {
	        try {
	        	JSONParser parser = new JSONParser();
	            FileReader reader = new FileReader(filePath);
	            return (JSONObject) parser.parse(reader);
	        } catch (Exception e) {
	            throw new RuntimeException("Failed to read JSON file: " + filePath + " >> " + e.getMessage());
	        }
	    }
	}

