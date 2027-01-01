package org.mmbase.util;

import java.io.IOException;
import java.net.*;

/**
 * Gives tests URLs like the ones of NodeURLStreamHandlerFactory (in mmbase-bridge), without a database.
 */
public class ResourceLoaderTestAccess {

    public static URL nodeURL(String name) throws MalformedURLException {
        return new URL(null, "http://localhost/node/" + name, new URLStreamHandler() {
                @Override
                protected URLConnection openConnection(URL u) {
                    return new Factory.Connection(u);
                }
            });
    }

    /**
     * Like in NodeURLStreamHandlerFactory, the connection is a nested class of the factory.
     */
    static abstract class Factory extends ResourceLoader.URLStreamHandlerFactory {
        static class Connection extends URLConnection {
            Connection(URL u) {
                super(u);
            }
            @Override
            public void connect() throws IOException {
                throw new IOException("Not connectable");
            }
        }
    }
}
