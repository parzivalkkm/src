// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETControlFlowNode.java

package soot.dava.internal.SET;

import java.util.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.jimple.GotoStmt;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.internal.SET:
//            SETNode, SETUnconditionalWhileNode

public abstract class SETControlFlowNode extends SETNode
{

    public SETControlFlowNode(AugmentedStmt characterizingStmt, IterableSet body)
    {
        super(body);
        this.characterizingStmt = characterizingStmt;
    }

    public AugmentedStmt get_CharacterizingStmt()
    {
        return characterizingStmt;
    }

    protected boolean resolve(SETNode parent)
    {
        Iterator iterator = parent.get_SubBodies().iterator();
        SETNode child;
        IterableSet childBody;
        Iterator asIt;
label0:
        do
            if(iterator.hasNext())
            {
                IterableSet subBody = (IterableSet)iterator.next();
                if(!subBody.contains(get_EntryStmt()))
                    continue;
                IterableSet childChain = (IterableSet)parent.get_Body2ChildChain().get(subBody);
                HashSet childUnion = new HashSet();
                Iterator iterator1 = childChain.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    child = (SETNode)iterator1.next();
                    childBody = child.get_Body();
                    childUnion.addAll(childBody);
                } while(!childBody.contains(characterizingStmt));
                break;
            } else
            {
                return true;
            }
        while(true);
        asIt = get_Body().snapshotIterator();
        do
        {
            if(!asIt.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)asIt.next();
            if(!childBody.contains(as))
                remove_AugmentedStmt(as);
            else
            if((child instanceof SETControlFlowNode) && !(child instanceof SETUnconditionalWhileNode))
            {
                SETControlFlowNode scfn = (SETControlFlowNode)child;
                if(scfn.get_CharacterizingStmt() == as || as.cpreds.size() == 1 && (as.get_Stmt() instanceof GotoStmt) && scfn.get_CharacterizingStmt() == as.cpreds.get(0))
                    remove_AugmentedStmt(as);
            }
        } while(true);
        return true;
    }

    private AugmentedStmt characterizingStmt;
}
