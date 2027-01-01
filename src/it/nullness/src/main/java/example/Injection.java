/*
 * SPDX-License-Identifier: Apache-2.0
 * See LICENSE file for details.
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
