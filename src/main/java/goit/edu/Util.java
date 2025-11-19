package goit.edu;

import com.google.gson.Gson;

public class Util {

    public static String convertToJson(User user) {
        return new Gson().toJson(user);
    }
}
