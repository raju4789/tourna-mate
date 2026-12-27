package com.tournament.management.config;

import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();

        // Do not overwrite destination properties with null source values.
        // (Default behaviour, but made explicit for clarity.)
        mapper.getConfiguration().setPropertyCondition(Conditions.isNotNull());

        // NOTE: We intentionally keep the default STANDARD matching strategy
        // (not STRICT) because the DTOs and entities legitimately differ in
        // type for some fields (e.g. AddMatchResultRequest#matchResultStatus is
        // an enum while MatchResult#matchResultStatus is a String).
        //
        // The generated id field (e.g. MatchResult#matchId) is explicitly
        // cleared in the mapper after conversion so that Hibernate always
        // treats newly created entities as new (DB-generated identity) rather
        // than detached instances.
        return mapper;
    }
}
