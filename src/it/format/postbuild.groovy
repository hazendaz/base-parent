/*
 * SPDX-License-Identifier: Apache-2.0
 * See LICENSE file for details.
 *
 * Copyright 2011-2027 Hazendaz
 */
for (dir in ['src/main/java', 'src/test/java']) {
    def source = new File(basedir, "$dir/Sample.java").text
    assert source.contains('class Sample')
    assert !source.contains('import java.util.List;')
}
for (dir in ['target/generated-sources', 'node_modules/vendor']) {
    assert new File(basedir, "$dir/Sample.java").text == 'import java.util.List;\n\nclass Sample {}\n'
}
