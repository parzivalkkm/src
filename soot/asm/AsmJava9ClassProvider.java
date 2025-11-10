// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AsmJava9ClassProvider.java

package soot.asm;

import java.io.IOException;
import java.net.URI;
import java.nio.file.*;
import java.util.Iterator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;

// Referenced classes of package soot.asm:
//            AsmClassSource

public class AsmJava9ClassProvider
    implements ClassProvider
{

    public AsmJava9ClassProvider()
    {
    }

    public ClassSource find(String cls)
    {
        String clsFile;
        IFoundFile file;
        Path p;
        clsFile = (new StringBuilder()).append(cls.replace('.', '/')).append(".class").toString();
        file = null;
        p = ModulePathSourceLocator.getRootModulesPathOfJDK();
        DirectoryStream stream;
        Throwable throwable;
        stream = Files.newDirectoryStream(p);
        throwable = null;
        try
        {
            Iterator iterator = stream.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Path entry = (Path)iterator.next();
                file = ModulePathSourceLocator.v().lookUpInVirtualFileSystem(entry.toUri().toString(), clsFile);
            } while(file == null);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(stream != null)
            if(throwable != null)
                try
                {
                    stream.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                stream.close();
        break MISSING_BLOCK_LABEL_233;
        Exception exception;
        exception;
        if(stream != null)
            if(throwable != null)
                try
                {
                    stream.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                stream.close();
        throw exception;
        FileSystemNotFoundException ex;
        ex;
        logger.debug("Could not read my modules (perhaps not Java 9?).");
        break MISSING_BLOCK_LABEL_233;
        IOException e;
        e;
        logger.debug(e.getMessage(), e);
        return file != null ? new AsmClassSource(cls, file) : null;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/asm/AsmJava9ClassProvider);

}
