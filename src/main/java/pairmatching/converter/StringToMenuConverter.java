package pairmatching.converter;

import pairmatching.domain.Menu;

public class StringToMenuConverter implements Converter<String, Menu> {

    @Override
    public Menu convert(String source) {
        return Menu.findBySymbol(source);
    }
}
