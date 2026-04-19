package com.practice.taskandprojectmanager.mapper;

import com.practice.taskandprojectmanager.dto.organization.OrganizationRequestDTO;
import com.practice.taskandprojectmanager.dto.organization.OrganizationResponseDTO;
import com.practice.taskandprojectmanager.model.Organization;

import java.util.List;

public class OrganizationMapper {

    public static Organization toEntity(OrganizationRequestDTO dto)
    {
        Organization organization=new Organization();

        organization.setName(dto.getName());

        organization.setLocation(dto.getLocation());

        return organization;
    }

    public static OrganizationResponseDTO toDTO(Organization organization)
    {
        OrganizationResponseDTO dto=new OrganizationResponseDTO();

        dto.setId(organization.getId());

        dto.setName(organization.getName());

        dto.setLocation(organization.getLocation());

        return dto;
    }

    public static List<OrganizationResponseDTO> toDTOList(List<Organization> organizations)
    {
        return organizations.stream().map(OrganizationMapper::toDTO).toList();
    }
}