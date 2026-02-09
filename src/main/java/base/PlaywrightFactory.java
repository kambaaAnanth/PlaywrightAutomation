package base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

import config.Configmanager;

import com.microsoft.playwright.Page;

public class PlaywrightFactory {

	private static ThreadLocal<Playwright> playwrite = new ThreadLocal<Playwright>();

	private static ThreadLocal<Browser> browser = new ThreadLocal<Browser>();

	private static ThreadLocal<Page> page = new ThreadLocal<Page>();

	public static Page initBrowser() {

		playwrite.set(Playwright.create());

		browser.set(playwrite.get().chromium().launch(new BrowserType.LaunchOptions()
				.setHeadless(Boolean.parseBoolean(Configmanager.getProperty("headless")))));

		BrowserContext context = browser.get().newContext();

		page.set(context.newPage());

		page.get().navigate(Configmanager.getProperty("url"));

		return page.get();
	}

	public static Page getPage() {

		return page.get();
	}

	public static void closeBrowser() {

		page.get().close();
		
	}

}
