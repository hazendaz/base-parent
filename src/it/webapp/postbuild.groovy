/*
 * SPDX-License-Identifier: Apache-2.0
 * See LICENSE file for details.
 *
 * Copyright 2011-2027 Hazendaz
 */
import java.util.zip.ZipFile

def archive = new File(basedir, 'target').listFiles().findAll { it.name.endsWith('.war') }.first()
new ZipFile(archive).withCloseable { zip ->
    assert zip.getEntry('WEB-INF/web.xml')
    for (name in ['LICENSE.txt', 'NOTICE.txt']) {
        def resource = zip.getEntry("META-INF/$name")
        assert resource : "Missing $name in $archive"
        assert zip.getInputStream(resource).getText('UTF-8') == new File(basedir, name).getText('UTF-8')
    }
}
