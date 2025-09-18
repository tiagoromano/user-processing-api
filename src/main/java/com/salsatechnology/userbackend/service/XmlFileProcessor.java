package com.salsatechnology.userbackend.service;

import com.salsatechnology.userbackend.dto.UserDTO;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.*;

@Component
public class XmlFileProcessor implements FileProcessor {
    @JacksonXmlRootElement(localName = "users")
    static public class UsersWrapper {
        @JacksonXmlElementWrapper(useWrapping = false)
        @JacksonXmlProperty(localName = "user")
        public List<UserDTO> user;
    }

    private final XmlMapper xmlMapper = new XmlMapper();

    public List<UserDTO> parse(InputStream is) throws Exception {
        UsersWrapper w = xmlMapper.readValue(is, UsersWrapper.class);
        if (w == null || w.user == null)
            return new ArrayList<>();
        else
            return w.user;
    }

    public String sourceType() {
        return "xml";
    }
}
