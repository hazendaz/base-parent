/*
 * SPDX-License-Identifier: Apache-2.0
 * See LICENSE file for details.
 *
 * Copyright 2011-2027 Hazendaz
 */
def log = new File(basedir, 'build.log').text
assert log.contains("[NullAway] @NonNull field 'missing' not initialized")
assert log.contains('[NullAway] dereferenced expression')
assert log.contains('[dereference.of.nullable]')
assert !log.contains('[initialization.')
for (field in ['service', 'mocked', 'injectable', 'tested', 'capturing']) {
    assert !log.contains("field '$field' not initialized")
}
