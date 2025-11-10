// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParityTagger.java

package soot.jimple.toolkits.annotation.parity;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.tagkit.*;
import soot.toolkits.graph.BriefUnitGraph;
import soot.toolkits.scalar.SimpleLiveLocals;

// Referenced classes of package soot.jimple.toolkits.annotation.parity:
//            ParityAnalysis

public class ParityTagger extends BodyTransformer
{

    public ParityTagger(soot.Singletons.Global g)
    {
    }

    public static ParityTagger v()
    {
        return G.v().soot_jimple_toolkits_annotation_parity_ParityTagger();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        boolean isInteractive = Options.v().interactive_mode();
        Options.v().set_interactive_mode(false);
        ParityAnalysis a;
        if(isInteractive)
        {
            soot.toolkits.scalar.LiveLocals sll = new SimpleLiveLocals(new BriefUnitGraph(b));
            Options.v().set_interactive_mode(isInteractive);
            a = new ParityAnalysis(new BriefUnitGraph(b), sll);
        } else
        {
            a = new ParityAnalysis(new BriefUnitGraph(b));
        }
        for(Iterator sIt = b.getUnits().iterator(); sIt.hasNext();)
        {
            Stmt s = (Stmt)sIt.next();
            HashMap parityVars = (HashMap)a.getFlowAfter(s);
            Iterator it = parityVars.keySet().iterator();
            do
            {
                if(!it.hasNext())
                    break;
                Value variable = (Value)it.next();
                if(!(variable instanceof IntConstant) && !(variable instanceof LongConstant))
                {
                    StringTag t = new StringTag((new StringBuilder()).append("Parity variable: ").append(variable).append(" ").append(parityVars.get(variable)).toString(), "Parity Analysis");
                    s.addTag(t);
                }
            } while(true);
            HashMap parityVarsUses = (HashMap)a.getFlowBefore(s);
            HashMap parityVarsDefs = (HashMap)a.getFlowAfter(s);
            Iterator valBoxIt = s.getUseBoxes().iterator();
            do
            {
                if(!valBoxIt.hasNext())
                    break;
                ValueBox vb = (ValueBox)valBoxIt.next();
                if(parityVarsUses.containsKey(vb.getValue()))
                {
                    String type = (String)parityVarsUses.get(vb.getValue());
                    addColorTag(vb, type);
                }
            } while(true);
            valBoxIt = s.getDefBoxes().iterator();
            while(valBoxIt.hasNext()) 
            {
                ValueBox vb = (ValueBox)valBoxIt.next();
                if(parityVarsDefs.containsKey(vb.getValue()))
                {
                    String type = (String)parityVarsDefs.get(vb.getValue());
                    addColorTag(vb, type);
                }
            }
        }

        Iterator keyIt = b.getMethod().getDeclaringClass().getTags().iterator();
        boolean keysAdded = false;
        do
        {
            if(!keyIt.hasNext())
                break;
            Object next = keyIt.next();
            if((next instanceof KeyTag) && ((KeyTag)next).analysisType().equals("Parity Analysis"))
                keysAdded = true;
        } while(true);
        if(!keysAdded)
        {
            b.getMethod().getDeclaringClass().addTag(new KeyTag(255, 0, 0, "Parity: Top", "Parity Analysis"));
            b.getMethod().getDeclaringClass().addTag(new KeyTag(45, 255, 84, "Parity: Bottom", "Parity Analysis"));
            b.getMethod().getDeclaringClass().addTag(new KeyTag(255, 248, 35, "Parity: Even", "Parity Analysis"));
            b.getMethod().getDeclaringClass().addTag(new KeyTag(174, 210, 255, "Parity: Odd", "Parity Analysis"));
        }
    }

    private void addColorTag(ValueBox vb, String type)
    {
        if(type.equals("bottom"))
            vb.addTag(new ColorTag(1, "Parity Analysis"));
        else
        if(type.equals("top"))
            vb.addTag(new ColorTag(0, "Parity Analysis"));
        else
        if(type.equals("even"))
            vb.addTag(new ColorTag(2, "Parity Analysis"));
        else
        if(type.equals("odd"))
            vb.addTag(new ColorTag(3, "Parity Analysis"));
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/parity/ParityTagger);

}
