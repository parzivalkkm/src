// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HardenedObjectInputStream.java

package ch.qos.logback.core.net;

import java.io.*;
import java.util.*;

public class HardenedObjectInputStream extends ObjectInputStream
{

    public HardenedObjectInputStream(InputStream in, String whilelist[])
        throws IOException
    {
        super(in);
        whitelistedClassNames = new ArrayList();
        if(whilelist != null)
        {
            for(int i = 0; i < whilelist.length; i++)
                whitelistedClassNames.add(whilelist[i]);

        }
    }

    public HardenedObjectInputStream(InputStream in, List whitelist)
        throws IOException
    {
        super(in);
        whitelistedClassNames = new ArrayList();
        whitelistedClassNames.addAll(whitelist);
    }

    protected Class resolveClass(ObjectStreamClass anObjectStreamClass)
        throws IOException, ClassNotFoundException
    {
        String incomingClassName = anObjectStreamClass.getName();
        if(!isWhitelisted(incomingClassName))
            throw new InvalidClassException("Unauthorized deserialization attempt", anObjectStreamClass.getName());
        else
            return super.resolveClass(anObjectStreamClass);
    }

    private boolean isWhitelisted(String incomingClassName)
    {
        for(int i = 0; i < JAVA_PACKAGES.length; i++)
            if(incomingClassName.startsWith(JAVA_PACKAGES[i]))
                return true;

        for(Iterator iterator = whitelistedClassNames.iterator(); iterator.hasNext();)
        {
            String whiteListed = (String)iterator.next();
            if(incomingClassName.equals(whiteListed))
                return true;
        }

        return false;
    }

    protected void addToWhitelist(List additionalAuthorizedClasses)
    {
        whitelistedClassNames.addAll(additionalAuthorizedClasses);
    }

    final List whitelistedClassNames;
    static final String JAVA_PACKAGES[] = {
        "java.lang", "java.util"
    };

}
