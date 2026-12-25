package com.bms.converter;

import com.bms.enums.OrganisationSize;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class OrganisationSizeConverter
        implements AttributeConverter<OrganisationSize, Short> {

    @Override
    public Short convertToDatabaseColumn(OrganisationSize size) {
        return size == null ? null : size.getCode();
    }

    @Override
    public OrganisationSize convertToEntityAttribute(Short code) {
        return code == null ? null : OrganisationSize.fromCode(code);
    }
}