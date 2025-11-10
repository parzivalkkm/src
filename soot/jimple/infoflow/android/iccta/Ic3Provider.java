// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ic3Provider.java

package soot.jimple.infoflow.android.iccta;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.Stmt;

// Referenced classes of package soot.jimple.infoflow.android.iccta:
//            Intent, IccLink, IccLinkProvider, App, 
//            Ic3ResultLoader, LoggingPoint, Ic3Data

public class Ic3Provider
    implements IccLinkProvider
{

    public Ic3Provider(String ic3Model)
    {
        this.ic3Model = null;
        this.ic3Model = ic3Model;
    }

    public List getIccLinks()
    {
        List iccLinks = new ArrayList();
        App app = Ic3ResultLoader.load(ic3Model);
        if(null == app)
        {
            logger.error("[IccTA] %s is not a valid IC3 model", ic3Model);
            return iccLinks;
        }
        Set intents = app.getIntents();
        Iterator iterator = intents.iterator();
label0:
        do
        {
            if(!iterator.hasNext())
                break;
            Intent intent = (Intent)iterator.next();
            if(intent.isImplicit())
            {
                if(null == intent.getAction())
                    continue;
                List targetedComps = intent.resolve(app.getComponentList());
                Iterator iterator1 = targetedComps.iterator();
                do
                {
                    Ic3Data.Application.Component targetComp;
                    do
                    {
                        if(!iterator1.hasNext())
                            continue label0;
                        targetComp = (Ic3Data.Application.Component)iterator1.next();
                    } while(!availableTargetedComponent(intent.getApp(), targetComp.getName()));
                    SootMethod fromSM = Scene.v().grabMethod(intent.getLoggingPoint().getCallerMethodSignature());
                    Stmt fromU = linkWithTarget(fromSM, intent.getLoggingPoint().getStmtSequence());
                    IccLink iccLink = new IccLink(fromSM, fromU, Scene.v().getSootClassUnsafe(targetComp.getName()));
                    iccLink.setExit_kind(targetComp.getKind().name());
                    iccLinks.add(iccLink);
                } while(true);
            }
            String targetCompName = intent.getComponentClass();
            if(availableTargetedComponent(intent.getApp(), targetCompName))
            {
                SootMethod fromSM = Scene.v().grabMethod(intent.getLoggingPoint().getCallerMethodSignature());
                if(fromSM != null)
                {
                    Stmt fromU = linkWithTarget(fromSM, intent.getLoggingPoint().getStmtSequence());
                    IccLink iccLink = new IccLink(fromSM, fromU, Scene.v().getSootClassUnsafe(targetCompName));
                    Iterator iterator2 = intent.getApp().getComponentList().iterator();
                    do
                    {
                        if(!iterator2.hasNext())
                            break;
                        Ic3Data.Application.Component comp = (Ic3Data.Application.Component)iterator2.next();
                        if(comp.getName().equals(targetCompName))
                            iccLink.setExit_kind(comp.getKind().name());
                    } while(true);
                    iccLinks.add(iccLink);
                }
            }
        } while(true);
        return iccLinks;
    }

    private Stmt linkWithTarget(SootMethod fromSM, int stmtIdx)
    {
        Body body = fromSM.retrieveActiveBody();
        int i = 0;
        for(Iterator iter = body.getUnits().snapshotIterator(); iter.hasNext();)
        {
            Stmt stmt = (Stmt)iter.next();
            if(i == stmtIdx)
                return stmt;
            i++;
        }

        return null;
    }

    private boolean availableTargetedComponent(App app, String targetedComponentName)
    {
        for(Iterator iterator = app.getComponentList().iterator(); iterator.hasNext();)
        {
            Ic3Data.Application.Component comp = (Ic3Data.Application.Component)iterator.next();
            if(comp.getName().equals(targetedComponentName))
                return true;
        }

        return false;
    }

    private final Logger logger = LoggerFactory.getLogger(getClass());
    private String ic3Model;
}
