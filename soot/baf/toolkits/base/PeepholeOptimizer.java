// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PeepholeOptimizer.java

package soot.baf.toolkits.base;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;

// Referenced classes of package soot.baf.toolkits.base:
//            Peephole

public class PeepholeOptimizer extends BodyTransformer
{

    public PeepholeOptimizer(soot.Singletons.Global g)
    {
    }

    public static PeepholeOptimizer v()
    {
        return G.v().soot_baf_toolkits_base_PeepholeOptimizer();
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        InputStream peepholeListingStream;
label0:
        {
            if(peepholesLoaded)
                break MISSING_BLOCK_LABEL_336;
            synchronized(loaderLock)
            {
                if(peepholesLoaded)
                    break MISSING_BLOCK_LABEL_322;
                peepholesLoaded = true;
                peepholeListingStream = null;
                peepholeListingStream = soot/baf/toolkits/base/PeepholeOptimizer.getResourceAsStream("/peephole.dat");
                if(peepholeListingStream != null)
                    break label0;
                logger.warn("Could not find peephole.dat in the classpath");
            }
            return;
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(peepholeListingStream));
        String line = null;
        List peepholes = new LinkedList();
        try
        {
            for(line = reader.readLine(); line != null; line = reader.readLine())
                if(line.length() > 0 && line.charAt(0) != '#')
                    peepholes.add(line);

        }
        catch(IOException e)
        {
            throw new RuntimeException((new StringBuilder()).append("IO error occured while reading file:  ").append(line).append(System.getProperty("line.separator")).append(e).toString());
        }
        try
        {
            reader.close();
            peepholeListingStream.close();
        }
        catch(IOException e)
        {
            logger.debug(e.getMessage(), e);
        }
        Iterator iterator1 = peepholes.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            String peepholeName = (String)iterator1.next();
            Class peepholeClass;
            if((peepholeClass = (Class)peepholeMap.get(peepholeName)) == null)
            {
                try
                {
                    peepholeClass = Class.forName((new StringBuilder()).append("soot.baf.toolkits.base.").append(peepholeName).toString());
                }
                catch(ClassNotFoundException e)
                {
                    throw new RuntimeException(e.toString());
                }
                peepholeMap.put(peepholeName, peepholeClass);
            }
        } while(true);
        obj;
        JVM INSTR monitorexit ;
        break MISSING_BLOCK_LABEL_336;
        exception;
        throw exception;
        for(boolean changed = true; changed;)
        {
            changed = false;
            Iterator iterator = peepholeMap.keySet().iterator();
            while(iterator.hasNext()) 
            {
                String peepholeName = (String)iterator.next();
                boolean peepholeWorked = true;
                while(peepholeWorked) 
                {
                    peepholeWorked = false;
                    Peephole p = null;
                    try
                    {
                        p = (Peephole)((Class)peepholeMap.get(peepholeName)).newInstance();
                    }
                    catch(IllegalAccessException e)
                    {
                        throw new RuntimeException(e.toString());
                    }
                    catch(InstantiationException e)
                    {
                        throw new RuntimeException(e.toString());
                    }
                    if(p.apply(body))
                    {
                        peepholeWorked = true;
                        changed = true;
                    }
                }
            }
        }

        return;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/baf/toolkits/base/PeepholeOptimizer);
    private final String packageName = "soot.baf.toolkits.base";
    private static boolean peepholesLoaded = false;
    private static final Object loaderLock = new Object();
    private final Map peepholeMap = new HashMap();

}
