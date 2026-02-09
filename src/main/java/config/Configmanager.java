package config;

import java.io.InputStream;
import java.util.Properties;

public class Configmanager {

	private static Properties prop;

	private static void loadProperties() {
		if (prop == null) {
			try {
				prop = new Properties();

				InputStream is = Configmanager.class.getClassLoader().getResourceAsStream("config/config.properties");

				if (is == null) {
					throw new RuntimeException("❌ config.properties file not found in classpath");
				}

				prop.load(is);

			} catch (Exception e) {
				throw new RuntimeException("❌ Failed to load config.properties file", e);
			}
		}
	}

	public static String getProperty(String key) {
		loadProperties();
		return prop.getProperty(key);
	}
}
