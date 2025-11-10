// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Layouts.java

package org.graphstream.ui.layout;

import java.security.AccessControlException;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.graphstream.ui.layout.springbox.implementations.SpringBox;

// Referenced classes of package org.graphstream.ui.layout:
//            Layout

public class Layouts
{

    public Layouts()
    {
    }

    public static Layout newLayoutAlgorithm()
    {
        String layoutClassName;
        try
        {
            layoutClassName = System.getProperty("gs.ui.layout");
            if(layoutClassName != null)
                logger.log(Level.WARNING, "\"gs.ui.layout\" is deprecated, use \"org.graphstream.ui.layout\" instead.");
            else
                layoutClassName = System.getProperty("org.graphstream.ui.layout");
        }
        catch(AccessControlException e)
        {
            layoutClassName = null;
        }
        if(layoutClassName == null)
            break MISSING_BLOCK_LABEL_97;
        Object object;
        Class c = Class.forName(layoutClassName);
        object = c.newInstance();
        if(object instanceof Layout)
            return (Layout)object;
        try
        {
            logger.warning(String.format("class '%s' is not a 'GraphRenderer'%n", new Object[] {
                object
            }));
        }
        catch(Exception e)
        {
            logger.log(Level.WARNING, "Cannot create layout.", e);
        }
        return new SpringBox(false);
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/ui/layout/Layouts.getSimpleName());

}
