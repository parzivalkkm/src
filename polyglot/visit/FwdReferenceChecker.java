// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FwdReferenceChecker.java

package polyglot.visit;

import java.util.HashSet;
import java.util.Set;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.types.*;

// Referenced classes of package polyglot.visit:
//            ContextVisitor, NodeVisitor

public class FwdReferenceChecker extends ContextVisitor
{

    public FwdReferenceChecker(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf);
        inInitialization = false;
        inStaticInit = false;
        fieldAssignLHS = null;
        declaredFields = new HashSet();
    }

    protected NodeVisitor enterCall(Node n)
        throws SemanticException
    {
        if(n instanceof FieldDecl)
        {
            FieldDecl fd = (FieldDecl)n;
            declaredFields.add(fd.fieldInstance());
            FwdReferenceChecker frc = (FwdReferenceChecker)copy();
            frc.inInitialization = true;
            frc.inStaticInit = fd.flags().isStatic();
            return frc;
        }
        if(n instanceof Initializer)
        {
            FwdReferenceChecker frc = (FwdReferenceChecker)copy();
            frc.inInitialization = true;
            frc.inStaticInit = ((Initializer)n).flags().isStatic();
            return frc;
        }
        if(n instanceof FieldAssign)
        {
            FwdReferenceChecker frc = (FwdReferenceChecker)copy();
            frc.fieldAssignLHS = (Field)((FieldAssign)n).left();
            return frc;
        }
        if(n instanceof Field)
            if(fieldAssignLHS == n)
                fieldAssignLHS = null;
            else
            if(inInitialization)
            {
                Field f = (Field)n;
                if(inStaticInit == f.fieldInstance().flags().isStatic() && context().currentClass().equals(f.fieldInstance().container()) && !declaredFields.contains(f.fieldInstance()) && f.isTargetImplicit())
                    throw new SemanticException("Illegal forward reference", f.position());
            }
        return this;
    }

    private boolean inInitialization;
    private boolean inStaticInit;
    private Field fieldAssignLHS;
    private Set declaredFields;
}
