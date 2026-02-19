package db;

import model.Contact;
import model.Phone;

import java.util.ArrayList;
import java.util.List;

public class DataBase {
    private List<Phone> phones = new ArrayList<>();

    public List<Phone> getPhones() {
        return phones;
    }

}
