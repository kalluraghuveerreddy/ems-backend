package com.raghu.emsbackend.dto;

import lombok.Getter;
import org.springframework.hateoas.Link;

import java.util.ArrayList;
import java.util.List;

@Getter
public class HateoasLink {
    private List<Link> links=new ArrayList<>();

    public void addLink(Link link) {
        links.add(link);
    }
}
