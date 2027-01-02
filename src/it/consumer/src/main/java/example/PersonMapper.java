/*
 * SPDX-License-Identifier: Apache-2.0
 * See LICENSE file for details.
 *
 * Copyright 2011-2027 Hazendaz
 */
package example;

import lombok.Getter;
import lombok.Setter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/** Maps a Lombok property to a differently named target property. */
@Mapper
public interface PersonMapper {

    /** Input bean. */
    @Getter
    @Setter
    class Person {
        private String name;
    }

    /** Output bean. */
    @Getter
    @Setter
    class Label {
        private String text;
    }

    /**
     * Maps a person to a label.
     * @param person source person
     * @return the label
     */
    @Mapping(source = "name", target = "text")
    Label map(Person person);
}
