package com.pmease.commons.xmt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class XmlHardeningTest {

    @Test
    void aDocumentWithAnExternalEntityIsRejected(@TempDir Path dir) throws IOException {
        Path secret = Files.writeString(dir.resolve("secret.txt"), "secret");
        String xml = "<?xml version=\"1.0\"?><!DOCTYPE bean [<!ENTITY x SYSTEM \"" + secret.toUri()
                + "\">]><bean>&x;</bean>";

        assertThrows(RuntimeException.class, () -> VersionedDocument.fromXML(xml));
    }

    @Test
    void aDocumentWithADoctypeIsRejected() {
        String xml = "<?xml version=\"1.0\"?><!DOCTYPE bean SYSTEM \"bean.dtd\"><bean/>";

        assertThrows(RuntimeException.class, () -> VersionedDocument.fromXML(xml));
    }

    @Test
    void aPlainDocumentIsRead() {
        assertEquals("bean", VersionedDocument.fromXML("<?xml version=\"1.0\"?><bean>text</bean>").getRootElement().getName());
    }
}
