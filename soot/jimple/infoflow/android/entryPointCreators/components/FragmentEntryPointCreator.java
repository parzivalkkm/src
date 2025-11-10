// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FragmentEntryPointCreator.java

package soot.jimple.infoflow.android.entryPointCreators.components;

import heros.TwoElementSet;
import java.util.Collections;
import java.util.List;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointConstants;
import soot.jimple.infoflow.android.manifest.IManifestHandler;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators.components:
//            AbstractComponentEntryPointCreator

public class FragmentEntryPointCreator extends AbstractComponentEntryPointCreator
{

    public FragmentEntryPointCreator(SootClass component, SootClass applicationClass, IManifestHandler manifest)
    {
        super(component, applicationClass, manifest);
    }

    protected void generateComponentLifecycle()
    {
        Local lcActivity = body.getParameterLocal(getDefaultMainMethodParams().size());
        if(!(lcActivity.getType() instanceof RefType))
        {
            throw new RuntimeException("Activities must be reference types");
        } else
        {
            RefType rtActivity = (RefType)lcActivity.getType();
            SootClass scActivity = rtActivity.getSootClass();
            TwoElementSet classAndFragment = new TwoElementSet(component, scActivity);
            Stmt afterOnAttachFragment = Jimple.v().newNopStmt();
            createIfStmt(afterOnAttachFragment);
            searchAndBuildMethod("void onAttachFragment(android.app.Fragment)", component, thisLocal, classAndFragment);
            body.getUnits().add(afterOnAttachFragment);
            generateFragmentLifecycle(component, thisLocal, scActivity);
            return;
        }
    }

    private void generateFragmentLifecycle(SootClass currentClass, Local classLocal, SootClass activity)
    {
        NopStmt endFragmentStmt = Jimple.v().newNopStmt();
        createIfStmt(endFragmentStmt);
        Stmt onAttachStmt = searchAndBuildMethod("void onAttach(android.app.Activity)", currentClass, classLocal, Collections.singleton(activity));
        if(onAttachStmt == null)
            body.getUnits().add(onAttachStmt = Jimple.v().newNopStmt());
        Stmt onCreateStmt = searchAndBuildMethod("void onCreate(android.os.Bundle)", currentClass, classLocal);
        if(onCreateStmt == null)
            body.getUnits().add(onCreateStmt = Jimple.v().newNopStmt());
        Stmt onCreateViewStmt = searchAndBuildMethod("android.view.View onCreateView(android.view.LayoutInflater,android.view.ViewGroup,android.os.Bundle)", currentClass, classLocal);
        if(onCreateViewStmt == null)
            body.getUnits().add(onCreateViewStmt = Jimple.v().newNopStmt());
        Stmt onViewCreatedStmt = searchAndBuildMethod("void onViewCreated(android.view.View,android.os.Bundle)", currentClass, classLocal);
        if(onViewCreatedStmt == null)
            body.getUnits().add(onViewCreatedStmt = Jimple.v().newNopStmt());
        Stmt onActCreatedStmt = searchAndBuildMethod("void onActivityCreated(android.os.Bundle)", currentClass, classLocal);
        if(onActCreatedStmt == null)
            body.getUnits().add(onActCreatedStmt = Jimple.v().newNopStmt());
        Stmt onStartStmt = searchAndBuildMethod("void onStart()", currentClass, classLocal);
        if(onStartStmt == null)
            body.getUnits().add(onStartStmt = Jimple.v().newNopStmt());
        Stmt onResumeStmt = Jimple.v().newNopStmt();
        body.getUnits().add(onResumeStmt);
        searchAndBuildMethod("void onResume()", currentClass, classLocal);
        addCallbackMethods();
        searchAndBuildMethod("void onPause()", currentClass, classLocal);
        createIfStmt(onResumeStmt);
        searchAndBuildMethod("void onSaveInstanceState(android.os.Bundle)", currentClass, classLocal);
        searchAndBuildMethod("void onStop()", currentClass, classLocal);
        createIfStmt(onCreateViewStmt);
        createIfStmt(onStartStmt);
        searchAndBuildMethod("void onDestroyView()", currentClass, classLocal);
        createIfStmt(onCreateViewStmt);
        searchAndBuildMethod("void onDestroy()", currentClass, classLocal);
        searchAndBuildMethod("void onDetach()", currentClass, classLocal);
        createIfStmt(onAttachStmt);
        body.getUnits().add(Jimple.v().newAssignStmt(classLocal, NullConstant.v()));
        body.getUnits().add(endFragmentStmt);
    }

    protected List getAdditionalMainMethodParams()
    {
        return Collections.singletonList(RefType.v("android.app.Activity"));
    }
}
