/*
 * SPDX-License-Identifier: Apache-2.0
 * See LICENSE file for details.
 *
 * Copyright 2011-2027 Hazendaz
 */
def log = new File(basedir, 'build.log').text
assert log.contains('Forbidden method invocation: java.lang.String#toLowerCase()')
