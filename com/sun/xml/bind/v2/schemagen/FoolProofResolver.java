// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FoolProofResolver.java

package com.sun.xml.bind.v2.schemagen;

import com.sun.xml.bind.Util;
import java.io.IOException;
import java.util.logging.Logger;
import javax.xml.bind.SchemaOutputResolver;
import javax.xml.transform.Result;

final class FoolProofResolver extends SchemaOutputResolver
{

    public FoolProofResolver(SchemaOutputResolver resolver)
    {
        if(!$assertionsDisabled && resolver == null)
        {
            throw new AssertionError();
        } else
        {
            this.resolver = resolver;
            return;
        }
    }

    public Result createOutput(String namespaceUri, String suggestedFileName)
        throws IOException
    {
        logger.entering(getClass().getName(), "createOutput", new Object[] {
            namespaceUri, suggestedFileName
        });
        Result r = resolver.createOutput(namespaceUri, suggestedFileName);
        if(r != null)
        {
            String sysId = r.getSystemId();
            logger.finer((new StringBuilder()).append("system ID = ").append(sysId).toString());
            if(sysId == null)
                throw new AssertionError("system ID cannot be null");
        }
        logger.exiting(getClass().getName(), "createOutput", r);
        return r;
    }

    private static final Logger logger = Util.getClassLogger();
    private final SchemaOutputResolver resolver;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/schemagen/FoolProofResolver.desiredAssertionStatus();

}
