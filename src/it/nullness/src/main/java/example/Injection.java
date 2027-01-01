/*
 * SPDX-License-Identifier: Apache-2.0
 * See LICENSE file for details.
 *
 * Copyright 2011-2027 Hazendaz
 */
package example;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public class Injection {
    @jakarta.inject.Inject Object service;
    @mockit.Mocked Object mocked;
    @mockit.Injectable Object injectable;
    @mockit.Tested Object tested;
    @mockit.Capturing Object capturing;

    Object missing;

    public int length(@Nullable String value) {
        return value.length();
    }
}
