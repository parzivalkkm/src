// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodFinalsChecker.java

package soot.javaToJimple;

import java.util.ArrayList;
import java.util.HashMap;
import polyglot.ast.*;
import polyglot.types.Flags;
import polyglot.util.IdentityKey;
import polyglot.visit.NodeVisitor;

// Referenced classes of package soot.javaToJimple:
//            LocalUsesChecker

public class MethodFinalsChecker extends NodeVisitor
{

    public HashMap typeToLocalsUsed()
    {
        return typeToLocalsUsed;
    }

    public ArrayList finalLocals()
    {
        return finalLocals;
    }

    public ArrayList inners()
    {
        return inners;
    }

    public ArrayList ccallList()
    {
        return ccallList;
    }

    public MethodFinalsChecker()
    {
    }

    public Node override(Node parent, Node n)
    {
        if(n instanceof LocalClassDecl)
        {
            inners.add(new IdentityKey(((LocalClassDecl)n).decl().type()));
            ClassBody localClassBody = ((LocalClassDecl)n).decl().body();
            LocalUsesChecker luc = new LocalUsesChecker();
            localClassBody.visit(luc);
            typeToLocalsUsed.put(new IdentityKey(((LocalClassDecl)n).decl().type()), luc.getLocals());
            return n;
        }
        if((n instanceof New) && ((New)n).anonType() != null)
        {
            inners.add(new IdentityKey(((New)n).anonType()));
            ClassBody anonClassBody = ((New)n).body();
            LocalUsesChecker luc = new LocalUsesChecker();
            anonClassBody.visit(luc);
            typeToLocalsUsed.put(new IdentityKey(((New)n).anonType()), luc.getLocals());
            return n;
        } else
        {
            return null;
        }
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        if(n instanceof LocalDecl)
        {
            LocalDecl ld = (LocalDecl)n;
            if(ld.flags().isFinal() && !finalLocals.contains(new IdentityKey(ld.localInstance())))
                finalLocals.add(new IdentityKey(ld.localInstance()));
        }
        if(n instanceof Formal)
        {
            Formal ld = (Formal)n;
            if(ld.flags().isFinal() && !finalLocals.contains(new IdentityKey(ld.localInstance())))
                finalLocals.add(new IdentityKey(ld.localInstance()));
        }
        if(n instanceof ConstructorCall)
            ccallList.add(n);
        return enter(n);
    }

    private final ArrayList inners = new ArrayList();
    private final ArrayList finalLocals = new ArrayList();
    private final HashMap typeToLocalsUsed = new HashMap();
    private final ArrayList ccallList = new ArrayList();
}
