package org.mmbase;

import org.junit.Test;
import static org.junit.Assert.*;

public class VersionTest {

    /**
     * Must also work if Version is in a jar whose manifest has no 'org/mmbase' section
     */
    @Test
    public void get() {
        assertNotNull(Version.get());
        assertNotNull(Version.getBuildDate());
        assertNotNull(Version.getSCMRevision());
    }
}
