// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MessageHandler.java

package soot.jimple.infoflow.android.iccta;

import java.util.*;
import soot.Scene;
import soot.SootClass;
import soot.util.Chain;

public class MessageHandler
{

    private MessageHandler()
    {
        handlerImpls = null;
    }

    public static MessageHandler v()
    {
        return instance;
    }

    public Set getAllHandlers()
    {
        if(null != handlerImpls) goto _L2; else goto _L1
_L1:
        SootClass handler;
        Iterator iter;
        handlerImpls = new HashSet();
        handler = Scene.v().getSootClass("android.os.Handler");
        iter = Scene.v().getApplicationClasses().snapshotIterator();
_L4:
        if(iter.hasNext())
        {
            SootClass sootClass = (SootClass)iter.next();
            SootClass tmpClass = sootClass.getSuperclassUnsafe();
            do
            {
                if(sootClass == null)
                    continue; /* Loop/switch isn't completed */
                if(sootClass.getName().equals(handler.getName()))
                {
                    handlerImpls.add(tmpClass);
                    continue; /* Loop/switch isn't completed */
                }
                sootClass = sootClass.getSuperclassUnsafe();
            } while(true);
        }
_L2:
        return handlerImpls;
        if(true) goto _L4; else goto _L3
_L3:
    }

    private static MessageHandler instance = new MessageHandler();
    private Set handlerImpls;

}
