// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullPointerColorer.java

package soot.jimple.toolkits.annotation.nullcheck;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.toolkits.annotation.tags.NullCheckTag;
import soot.tagkit.*;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.scalar.FlowSet;

// Referenced classes of package soot.jimple.toolkits.annotation.nullcheck:
//            BranchedRefVarsAnalysis

public class NullPointerColorer extends BodyTransformer
{

    public NullPointerColorer(soot.Singletons.Global g)
    {
    }

    public static NullPointerColorer v()
    {
        return G.v().soot_jimple_toolkits_annotation_nullcheck_NullPointerColorer();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        BranchedRefVarsAnalysis analysis = new BranchedRefVarsAnalysis(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b));
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext();)
        {
            Unit s = (Unit)iterator.next();
            FlowSet beforeSet = (FlowSet)analysis.getFlowBefore(s);
            ValueBox vBox;
            for(Iterator iterator2 = s.getUseBoxes().iterator(); iterator2.hasNext(); addColorTags(vBox, beforeSet, s, analysis))
                vBox = (ValueBox)iterator2.next();

            FlowSet afterSet = (FlowSet)analysis.getFallFlowAfter(s);
            Iterator iterator3 = s.getDefBoxes().iterator();
            while(iterator3.hasNext()) 
            {
                ValueBox vBox = (ValueBox)iterator3.next();
                addColorTags(vBox, afterSet, s, analysis);
            }
        }

        boolean keysAdded = false;
        SootClass declaringClass = b.getMethod().getDeclaringClass();
        Iterator iterator1 = declaringClass.getTags().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Tag next = (Tag)iterator1.next();
            if((next instanceof KeyTag) && "NullCheckTag".equals(((KeyTag)next).analysisType()))
                keysAdded = true;
        } while(true);
        if(!keysAdded)
        {
            declaringClass.addTag(new KeyTag(0, "Nullness: Null", "NullCheckTag"));
            declaringClass.addTag(new KeyTag(1, "Nullness: Not Null", "NullCheckTag"));
            declaringClass.addTag(new KeyTag(3, "Nullness: Nullness Unknown", "NullCheckTag"));
        }
    }

    private void addColorTags(ValueBox vBox, FlowSet set, Unit u, BranchedRefVarsAnalysis analysis)
    {
        Value val = vBox.getValue();
        if(val.getType() instanceof RefLikeType)
            switch(analysis.anyRefInfo(val, set))
            {
            case 1: // '\001'
                u.addTag(new StringTag((new StringBuilder()).append(val).append(": Null").toString(), "NullCheckTag"));
                vBox.addTag(new ColorTag(0, "NullCheckTag"));
                break;

            case 2: // '\002'
                u.addTag(new StringTag((new StringBuilder()).append(val).append(": NonNull").toString(), "NullCheckTag"));
                vBox.addTag(new ColorTag(1, "NullCheckTag"));
                break;

            case 99: // 'c'
                u.addTag(new StringTag((new StringBuilder()).append(val).append(": Nullness Unknown").toString(), "NullCheckTag"));
                vBox.addTag(new ColorTag(3, "NullCheckTag"));
                break;

            case 0: // '\0'
                u.addTag(new StringTag((new StringBuilder()).append(val).append(": Nullness Unknown").toString(), "NullCheckTag"));
                vBox.addTag(new ColorTag(3, "NullCheckTag"));
                break;
            }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/nullcheck/NullPointerColorer);

}
