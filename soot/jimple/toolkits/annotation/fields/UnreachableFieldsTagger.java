// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnreachableFieldsTagger.java

package soot.jimple.toolkits.annotation.fields;

import java.util.*;
import soot.*;
import soot.jimple.FieldRef;
import soot.jimple.toolkits.callgraph.ReachableMethods;
import soot.tagkit.ColorTag;
import soot.tagkit.StringTag;
import soot.util.Chain;

public class UnreachableFieldsTagger extends SceneTransformer
{

    public UnreachableFieldsTagger(soot.Singletons.Global g)
    {
    }

    public static UnreachableFieldsTagger v()
    {
        return G.v().soot_jimple_toolkits_annotation_fields_UnreachableFieldsTagger();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        ArrayList fieldList = new ArrayList();
        for(Iterator getClassesIt = Scene.v().getApplicationClasses().iterator(); getClassesIt.hasNext();)
        {
            SootClass appClass = (SootClass)getClassesIt.next();
            Iterator getFieldsIt = appClass.getFields().iterator();
            while(getFieldsIt.hasNext()) 
            {
                SootField field = (SootField)getFieldsIt.next();
                fieldList.add(field);
            }
        }

        for(Iterator getClassesIt = Scene.v().getApplicationClasses().iterator(); getClassesIt.hasNext();)
        {
            SootClass appClass = (SootClass)getClassesIt.next();
            Iterator mIt = appClass.getMethods().iterator();
            while(mIt.hasNext()) 
            {
                SootMethod sm = (SootMethod)mIt.next();
                if(sm.hasActiveBody() && Scene.v().getReachableMethods().contains(sm))
                {
                    Body b = sm.getActiveBody();
                    Iterator usesIt = b.getUseBoxes().iterator();
                    while(usesIt.hasNext()) 
                    {
                        ValueBox vBox = (ValueBox)usesIt.next();
                        soot.Value v = vBox.getValue();
                        if(v instanceof FieldRef)
                        {
                            FieldRef fieldRef = (FieldRef)v;
                            SootField f = fieldRef.getField();
                            if(fieldList.contains(f))
                            {
                                int index = fieldList.indexOf(f);
                                fieldList.remove(index);
                            }
                        }
                    }
                }
            }
        }

        SootField unusedField;
        for(Iterator unusedIt = fieldList.iterator(); unusedIt.hasNext(); unusedField.addTag(new ColorTag(0, true, "Unreachable Fields")))
        {
            unusedField = (SootField)unusedIt.next();
            unusedField.addTag(new StringTag((new StringBuilder()).append("Field ").append(unusedField.getName()).append(" is not used!").toString(), "Unreachable Fields"));
        }

    }
}
