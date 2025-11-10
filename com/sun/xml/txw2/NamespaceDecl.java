// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NamespaceDecl.java

package com.sun.xml.txw2;


// Referenced classes of package com.sun.xml.txw2:
//            Document

final class NamespaceDecl
{

    NamespaceDecl(char uniqueId, String uri, String prefix, boolean requirePrefix)
    {
        dummyPrefix = (new StringBuilder(2)).append('\0').append(uniqueId).toString();
        this.uri = uri;
        this.prefix = prefix;
        this.requirePrefix = requirePrefix;
        this.uniqueId = uniqueId;
    }

    final String uri;
    boolean requirePrefix;
    final String dummyPrefix;
    final char uniqueId;
    String prefix;
    boolean declared;
    NamespaceDecl next;
}
