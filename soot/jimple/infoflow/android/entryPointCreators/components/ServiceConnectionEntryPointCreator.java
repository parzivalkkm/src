// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ServiceConnectionEntryPointCreator.java

package soot.jimple.infoflow.android.entryPointCreators.components;

import soot.*;
import soot.jimple.Jimple;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointConstants;
import soot.jimple.infoflow.android.manifest.IManifestHandler;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators.components:
//            AbstractComponentEntryPointCreator

public class ServiceConnectionEntryPointCreator extends AbstractComponentEntryPointCreator
{

    public ServiceConnectionEntryPointCreator(SootClass component, SootClass applicationClass, IManifestHandler manifest)
    {
        super(component, applicationClass, manifest);
    }

    protected void generateComponentLifecycle()
    {
        searchAndBuildMethod("void onServiceConnected(android.content.ComponentName,android.os.IBinder)", component, thisLocal);
        soot.jimple.NopStmt startWhileStmt = Jimple.v().newNopStmt();
        soot.jimple.NopStmt endWhileStmt = Jimple.v().newNopStmt();
        body.getUnits().add(startWhileStmt);
        createIfStmt(endWhileStmt);
        addCallbackMethods();
        body.getUnits().add(endWhileStmt);
        createIfStmt(startWhileStmt);
        searchAndBuildMethod("void onServiceDisconnected(android.content.ComponentName)", component, thisLocal);
    }
}
