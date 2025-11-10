// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Dava.java

package soot.dava;

import java.io.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.Jimple;
import soot.util.IterableSet;

// Referenced classes of package soot.dava:
//            DavaBody

public class Dava
{

    public Dava(soot.Singletons.Global g)
    {
        iOut = null;
        currentPackageContext = null;
    }

    public static Dava v()
    {
        return G.v().soot_dava_Dava();
    }

    public void set_CurrentPackage(String cp)
    {
        currentPackage = cp;
    }

    public String get_CurrentPackage()
    {
        return currentPackage;
    }

    public void set_CurrentPackageContext(IterableSet cpc)
    {
        currentPackageContext = cpc;
    }

    public IterableSet get_CurrentPackageContext()
    {
        return currentPackageContext;
    }

    public DavaBody newBody(SootMethod m)
    {
        return new DavaBody(m);
    }

    public DavaBody newBody(Body b)
    {
        return new DavaBody(b);
    }

    public Local newLocal(String name, Type t)
    {
        return Jimple.v().newLocal(name, t);
    }

    public void log(String s)
    {
        if(LOG_TO_SCREEN != null)
        {
            LOG_TO_SCREEN.println(s);
            LOG_TO_SCREEN.flush();
        }
        if(LOG_TO_FILE != null)
        {
            if(iOut == null)
                try
                {
                    iOut = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(LOG_TO_FILE), "US-ASCII"));
                }
                catch(FileNotFoundException fnfe)
                {
                    logger.debug((new StringBuilder()).append("Unable to open ").append(LOG_TO_FILE).toString());
                    logger.error(fnfe.getMessage(), fnfe);
                    throw new CompilationDeathException(0);
                }
                catch(UnsupportedEncodingException uee)
                {
                    logger.debug("This system doesn't support US-ASCII encoding!!");
                    logger.error(uee.getMessage(), uee);
                    throw new CompilationDeathException(0);
                }
            try
            {
                iOut.write(s);
                iOut.write("\n");
                iOut.flush();
            }
            catch(IOException ioe)
            {
                logger.debug((new StringBuilder()).append("Unable to write to ").append(LOG_TO_FILE).toString());
                logger.error(ioe.getMessage(), ioe);
                throw new CompilationDeathException(0);
            }
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dava/Dava);
    private static final String LOG_TO_FILE = null;
    private static final PrintStream LOG_TO_SCREEN = null;
    private Writer iOut;
    private IterableSet currentPackageContext;
    private String currentPackage;

}
