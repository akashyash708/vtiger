package com.crm.AdvSelenium.GenericLibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class JavaUtility {

	public String getDateAndTime(String Pattern) {
		Calendar c = Calendar.getInstance();
		Date d = c.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat(Pattern);
		String data = sdf.format(d);
		return data;
	}
}
