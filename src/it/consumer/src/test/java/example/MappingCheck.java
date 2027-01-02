/*
 * SPDX-License-Identifier: Apache-2.0
 * See LICENSE file for details.
 *
 * Copyright 2011-2027 Hazendaz
 */
package example;

/** Exercises the generated mapper from the test classpath. */
public final class MappingCheck {
    /** Returns the mapped name.
     * @return mapped text
     */
    public static String mapName() {
        PersonMapper.Person person = new PersonMapper.Person();
        person.setName("Ada");
        return new PersonMapperImpl().map(person).getText();
    }
}
