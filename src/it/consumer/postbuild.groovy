/*
 * SPDX-License-Identifier: Apache-2.0
 * See LICENSE file for details.
 *
 * Copyright 2011-2027 Hazendaz
 */
import java.util.zip.ZipFile

def artifacts = [
    '': 'example/PersonMapperImpl.class',
    '-tests': 'example/MappingCheck.class',
    '-sources': 'example/PersonMapper.java',
    '-test-sources': 'example/MappingCheck.java',
    '-javadoc': 'example/PersonMapper.html',
    '-test-javadoc': 'example/MappingCheck.html'
]
def jars = new File(basedir, 'target').listFiles().findAll { it.name.endsWith('.jar') }
def main = jars.find { it.name ==~ /consumer-\d[\d.]*(-SNAPSHOT)?\.jar/ }
assert main
artifacts.each { suffix, entry ->
    def archive = new File(main.parentFile, main.name.replace('.jar', suffix + '.jar'))
    new ZipFile(archive).withCloseable { zip ->
        assert zip.getEntry(entry)
        for (name in ['LICENSE.txt', 'NOTICE.txt']) {
            def resource = zip.getEntry("META-INF/$name")
            assert resource : "Missing $name in $archive"
            assert zip.getInputStream(resource).getText('UTF-8') == new File(basedir, name).getText('UTF-8')
        }
    }
}

def urls = ['classes', 'test-classes'].collect { new File(basedir, "target/$it").toURI().toURL() }
new URLClassLoader(urls as URL[]).withCloseable { loader ->
    assert loader.loadClass('example.MappingCheck').mapName() == 'Ada'
}
