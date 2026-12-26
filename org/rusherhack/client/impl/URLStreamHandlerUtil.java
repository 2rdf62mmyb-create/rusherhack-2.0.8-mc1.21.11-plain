/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import org.rusherhack.client.impl.IPluginUtil;
import org.rusherhack.client.impl.URLConnectionUtil;

public final class URLStreamHandlerUtil
extends URLStreamHandler {
    public final /* synthetic */ IPluginUtil iPluginUtil;

    public URLStreamHandlerUtil(IPluginUtil object) {
        URLStreamHandlerUtil uRLStreamHandlerUtil = object2;
        Object object2 = object;
        object = uRLStreamHandlerUtil;
        ((URLStreamHandlerUtil)object).iPluginUtil = object2;
        ((URLStreamHandler)object)();
    }

    @Override
    public URLConnection openConnection(URL object) {
        URLStreamHandlerUtil uRLStreamHandlerUtil = object2;
        Object object2 = object;
        object = uRLStreamHandlerUtil;
        return new URLConnectionUtil((URLStreamHandlerUtil)object, (URL)object2);
    }
}

