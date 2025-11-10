// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETSwitchNode.java

package soot.dava.internal.SET;

import java.util.*;
import soot.Value;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.AST.ASTSwitchNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.finders.SwitchNode;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.internal.SET:
//            SETDagNode

public class SETSwitchNode extends SETDagNode
{

    public SETSwitchNode(AugmentedStmt characterizingStmt, Value key, IterableSet body, List switchNodeList, IterableSet junkBody)
    {
        super(characterizingStmt, body);
        this.key = key;
        this.switchNodeList = switchNodeList;
        for(Iterator it = switchNodeList.iterator(); it.hasNext(); add_SubBody(((SwitchNode)it.next()).get_Body()));
        add_SubBody(junkBody);
    }

    public IterableSet get_NaturalExits()
    {
        return new IterableSet();
    }

    public ASTNode emit_AST()
    {
        LinkedList indexList = new LinkedList();
        Map index2ASTBody = new HashMap();
        for(Iterator it = switchNodeList.iterator(); it.hasNext();)
        {
            SwitchNode sn = (SwitchNode)it.next();
            Object lastIndex = sn.get_IndexSet().last();
            Iterator iit = sn.get_IndexSet().iterator();
            while(iit.hasNext()) 
            {
                Object index = iit.next();
                indexList.addLast(index);
                if(index != lastIndex)
                    index2ASTBody.put(index, null);
                else
                    index2ASTBody.put(index, emit_ASTBody((IterableSet)get_Body2ChildChain().get(sn.get_Body())));
            }
        }

        return new ASTSwitchNode(get_Label(), key, indexList, index2ASTBody);
    }

    public AugmentedStmt get_EntryStmt()
    {
        return get_CharacterizingStmt();
    }

    private List switchNodeList;
    private Value key;
}
