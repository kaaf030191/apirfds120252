package com.epiis.apirfds120252.auxobject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Users {
	public static List<Map<String, String>> listUser = new ArrayList<>() {{
		add(new HashMap<String, String>() {{
			put("userName", "kaaf030191");
			put("password", "030191");
		}});

		add(new HashMap<String, String>() {{
			put("userName", "alice300719");
			put("password", "030191");
		}});
	}};

	public static Map<String, String> loadByUserName(String userName) {
		return Users.listUser.stream()
			.filter(userMap -> userName.equals(userMap.get("userName")))
			.findFirst().get();
	}
}