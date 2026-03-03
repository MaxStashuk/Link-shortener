package pl.edu.pja.tpo10.services;

import pl.edu.pja.tpo10.models.Link;
import pl.edu.pja.tpo10.models.LinkDto;
import pl.edu.pja.tpo10.models.ResponseDto;

public class DtoMapper {
    public static Link toLink(LinkDto dto) {
        Link link = new Link();
        link.setName(dto.getName());
        link.setTargetUrl(dto.getTargetUrl());
        link.setPassword(dto.getPassword());
        return link;
    }

    public static ResponseDto toDto(Link link) {
        ResponseDto dto = new ResponseDto();
        dto.setId(link.getId());
        dto.setName(link.getName());
        dto.setTargetUrl(link.getTargetUrl());
        dto.setRedirectUrl(link.getRedirectUrl());
        dto.setVisits(link.getVisits());
        dto.setHasPassword(link.getPassword() != null);
        return dto;
    }

}
