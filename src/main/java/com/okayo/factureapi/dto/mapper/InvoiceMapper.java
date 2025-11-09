package com.okayo.factureapi.dto.mapper;

import com.okayo.factureapi.dto.request.InvoiceCreateDTO;
import com.okayo.factureapi.dto.request.InvoiceItemCreateDTO;
import com.okayo.factureapi.dto.response.InvoiceItemResponseDTO;
import com.okayo.factureapi.dto.response.InvoiceResponseDTO;
import com.okayo.factureapi.model.Invoice;
import com.okayo.factureapi.model.InvoiceItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ClientMapper.class, ProductMapper.class})
    public interface InvoiceMapper {
        @Mapping(target = "client.id", source = "clientId")
        Invoice toEntity(InvoiceCreateDTO invoiceDTO);

        @Mapping(target = "clientId", source = "client.id")
        @Mapping(target = "clientName", source = "client.name")
        @Mapping(target = "items", source = "items")
        InvoiceResponseDTO toResponseDTO(Invoice invoice);

        @Mapping(target = "product.id", source = "productId")
        InvoiceItem toItemEntity(InvoiceItemCreateDTO itemCreateDTO);

        @Mapping(target = "invoiceItemId", source = "id")
        @Mapping(target = "productId", source = "product.id")
        @Mapping(target = "name", source = "product.name")
        InvoiceItemResponseDTO toItemResponseDTO(InvoiceItem item);

        List<InvoiceResponseDTO> toItemResponseDTOs(List<InvoiceItem> Items);
    }

