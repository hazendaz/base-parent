/*
 * SPDX-License-Identifier: Apache-2.0
 * See LICENSE file for details.
 *
 * Copyright 2011-2027 Hazendaz
 */
for (dir in ['src/main/java', 'src/test/java', 'target/generated-sources', 'node_modules/vendor']) {
    def file = new File(basedir, "$dir/Sample.java")
    file.parentFile.mkdirs()
    file.text = 'import java.util.List;\n\nclass Sample {}\n'
}
