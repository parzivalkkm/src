// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BodyPack.java

package soot;

import java.util.Iterator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.options.Options;
import soot.toolkits.graph.interaction.InteractionHandler;

// Referenced classes of package soot:
//            Pack, Transform, Body

public class BodyPack extends Pack
{

    public BodyPack(String name)
    {
        super(name);
    }

    protected void internalApply(Body b)
    {
        boolean interactive_mode = Options.v().interactive_mode();
        Iterator iterator = iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Transform t = (Transform)iterator.next();
            if(interactive_mode)
                InteractionHandler.v().handleNewAnalysis(t, b);
            t.apply(b);
            if(interactive_mode)
                InteractionHandler.v().handleTransformDone(t, b);
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/BodyPack);

}
