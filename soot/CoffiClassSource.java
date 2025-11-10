// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CoffiClassSource.java

package soot;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.coffi.Util;
import soot.javaToJimple.IInitialResolver;
import soot.options.Options;
import soot.tagkit.SourceFileTag;

// Referenced classes of package soot:
//            ClassSource, IFoundFile, SootClass

public class CoffiClassSource extends ClassSource
{

    public CoffiClassSource(String className, IFoundFile foundFile)
    {
        super(className);
        if(foundFile == null)
        {
            throw new IllegalStateException("Error: The FoundFile must not be null.");
        } else
        {
            this.foundFile = foundFile;
            classFile = foundFile.inputStream();
            fileName = foundFile.getFile().getAbsolutePath();
            zipFileName = foundFile.isZipFile() ? foundFile.getFilePath() : null;
            return;
        }
    }

    public CoffiClassSource(String className, InputStream classFile, String fileName)
    {
        super(className);
        if(classFile == null || fileName == null)
        {
            throw new IllegalStateException("Error: The class file input strean and file name must not be null.");
        } else
        {
            this.classFile = classFile;
            this.fileName = fileName;
            zipFileName = null;
            foundFile = null;
            return;
        }
    }

    public soot.javaToJimple.IInitialResolver.Dependencies resolve(SootClass sc)
    {
        List references;
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("resolving [from .class]: ").append(className).toString());
        references = new ArrayList();
        Util.v().resolveFromClassFile(sc, classFile, fileName, references);
        close();
        break MISSING_BLOCK_LABEL_77;
        Exception exception;
        exception;
        close();
        throw exception;
        addSourceFileTag(sc);
        soot.javaToJimple.IInitialResolver.Dependencies deps = new soot.javaToJimple.IInitialResolver.Dependencies();
        deps.typesToSignature.addAll(references);
        return deps;
    }

    private void addSourceFileTag(SootClass sc)
    {
        if(fileName == null && zipFileName == null)
            return;
        SourceFileTag tag = (SourceFileTag)sc.getTag("SourceFileTag");
        if(tag == null)
        {
            tag = new SourceFileTag();
            sc.addTag(tag);
        }
        if(tag.getSourceFile() == null)
        {
            String name = zipFileName != null ? (new File(zipFileName)).getName() : (new File(fileName)).getName();
            tag.setSourceFile(name);
        }
    }

    public void close()
    {
        try
        {
            if(classFile != null)
            {
                classFile.close();
                classFile = null;
            }
        }
        catch(IOException e)
        {
            throw new RuntimeException("Error: Failed to close source input stream.", e);
        }
        if(foundFile != null)
        {
            foundFile.close();
            foundFile = null;
        }
        break MISSING_BLOCK_LABEL_79;
        Exception exception;
        exception;
        if(foundFile != null)
        {
            foundFile.close();
            foundFile = null;
        }
        throw exception;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/CoffiClassSource);
    private IFoundFile foundFile;
    private InputStream classFile;
    private final String fileName;
    private final String zipFileName;

}
