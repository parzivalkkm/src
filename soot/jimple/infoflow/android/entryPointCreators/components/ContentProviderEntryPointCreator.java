// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentProviderEntryPointCreator.java

package soot.jimple.infoflow.android.entryPointCreators.components;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.Jimple;
import soot.jimple.NopStmt;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointConstants;
import soot.jimple.infoflow.android.manifest.IManifestHandler;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators.components:
//            AbstractComponentEntryPointCreator

public class ContentProviderEntryPointCreator extends AbstractComponentEntryPointCreator
{

    public ContentProviderEntryPointCreator(SootClass component, SootClass applicationClass, IManifestHandler manifest)
    {
        super(component, applicationClass, manifest);
    }

    protected void generateComponentLifecycle()
    {
        UnitPatchingChain units = body.getUnits();
        NopStmt startWhileStmt = Jimple.v().newNopStmt();
        NopStmt endWhileStmt = Jimple.v().newNopStmt();
        units.add(startWhileStmt);
        createIfStmt(endWhileStmt);
        addCallbackMethods();
        NopStmt beforeCallbacksStmt = Jimple.v().newNopStmt();
        units.add(beforeCallbacksStmt);
        Iterator iterator = AndroidEntryPointConstants.getContentproviderLifecycleMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String methodSig = (String)iterator.next();
            SootMethod sm = findMethod(component, methodSig);
            if(sm != null && !sm.getSubSignature().equals("boolean onCreate()"))
            {
                NopStmt afterMethodStmt = Jimple.v().newNopStmt();
                createIfStmt(afterMethodStmt);
                buildMethodCall(sm, thisLocal);
                units.add(afterMethodStmt);
            }
        } while(true);
        createIfStmt(beforeCallbacksStmt);
        units.add(endWhileStmt);
    }
}
