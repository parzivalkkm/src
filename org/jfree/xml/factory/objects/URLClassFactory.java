// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   URLClassFactory.java

package org.jfree.xml.factory.objects;


// Referenced classes of package org.jfree.xml.factory.objects:
//            ClassFactoryImpl, URLObjectDescription

public class URLClassFactory extends ClassFactoryImpl
{

    public URLClassFactory()
    {
        registerClass(java.net.URL.class, new URLObjectDescription());
    }
}
