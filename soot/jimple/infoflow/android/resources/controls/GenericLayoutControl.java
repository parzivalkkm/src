// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericLayoutControl.java

package soot.jimple.infoflow.android.resources.controls;

import java.util.Collections;
import java.util.Map;
import soot.SootClass;
import soot.jimple.infoflow.sourcesSinks.definitions.*;

// Referenced classes of package soot.jimple.infoflow.android.resources.controls:
//            AndroidLayoutControl

public class GenericLayoutControl extends AndroidLayoutControl
{

    public GenericLayoutControl(int id, SootClass viewClass, Map additionalAttributes)
    {
        super(id, viewClass, additionalAttributes);
    }

    public GenericLayoutControl(int id, SootClass viewClass)
    {
        super(id, viewClass);
    }

    public GenericLayoutControl(SootClass viewClass)
    {
        super(viewClass);
    }

    public ISourceSinkDefinition getSourceDefinition()
    {
        return UI_SOURCE_DEF;
    }

    protected static final ISourceSinkDefinition UI_SOURCE_DEF;

    static 
    {
        UI_SOURCE_DEF = new MethodSourceSinkDefinition(null, null, Collections.singleton(AccessPathTuple.fromPathElements(Collections.singletonList("content"), Collections.singletonList("java.lang.Object"), SourceSinkType.Source)), soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.MethodCall);
    }
}
