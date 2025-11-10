// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentVisitor.java

package com.sun.xml.txw2;


// Referenced classes of package com.sun.xml.txw2:
//            Attribute, NamespaceDecl

interface ContentVisitor
{

    public abstract void onStartDocument();

    public abstract void onEndDocument();

    public abstract void onEndTag();

    public abstract void onPcdata(StringBuilder stringbuilder);

    public abstract void onCdata(StringBuilder stringbuilder);

    public abstract void onStartTag(String s, String s1, Attribute attribute, NamespaceDecl namespacedecl);

    public abstract void onComment(StringBuilder stringbuilder);
}
