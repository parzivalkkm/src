// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AsmClassSource.java

package soot.asm;

import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import org.objectweb.asm.ClassReader;
import soot.*;
import soot.javaToJimple.IInitialResolver;

// Referenced classes of package soot.asm:
//            SootClassBuilder

public class AsmClassSource extends ClassSource
{

    protected AsmClassSource(String cls, IFoundFile foundFile)
    {
        super(cls);
        if(foundFile == null)
        {
            throw new IllegalStateException("Error: The FoundFile must not be null.");
        } else
        {
            this.foundFile = foundFile;
            return;
        }
    }

    public soot.javaToJimple.IInitialResolver.Dependencies resolve(SootClass sc)
    {
        InputStream d = null;
        soot.javaToJimple.IInitialResolver.Dependencies dependencies;
        Exception exception;
        try
        {
            d = foundFile.inputStream();
            ClassReader clsr = new ClassReader(d);
            SootClassBuilder scb = new SootClassBuilder(sc);
            clsr.accept(scb, 4);
            soot.javaToJimple.IInitialResolver.Dependencies deps = new soot.javaToJimple.IInitialResolver.Dependencies();
            deps.typesToSignature.addAll(scb.deps);
            if(!sc.hasOuterClass() && className.contains("$"))
            {
                String outerClassName;
                if(className.contains("$-"))
                    outerClassName = className.substring(0, className.indexOf("$-"));
                else
                    outerClassName = className.substring(0, className.lastIndexOf('$'));
                sc.setOuterClass(SootResolver.v().makeClassRef(outerClassName));
            }
            dependencies = deps;
        }
        catch(IOException e)
        {
            throw new RuntimeException("Error: Failed to create class reader from class source.", e);
        }
        try
        {
            if(d != null)
            {
                d.close();
                d = null;
            }
        }
        catch(IOException e)
        {
            throw new RuntimeException("Error: Failed to close source input stream.", e);
        }
        close();
        break MISSING_BLOCK_LABEL_191;
        exception;
        close();
        throw exception;
        return dependencies;
        Exception exception1;
        exception1;
        try
        {
            if(d != null)
            {
                d.close();
                d = null;
            }
        }
        catch(IOException e)
        {
            throw new RuntimeException("Error: Failed to close source input stream.", e);
        }
        close();
        break MISSING_BLOCK_LABEL_248;
        Exception exception2;
        exception2;
        close();
        throw exception2;
        throw exception1;
    }

    public void close()
    {
        if(foundFile != null)
        {
            foundFile.close();
            foundFile = null;
        }
    }

    protected IFoundFile foundFile;
}
