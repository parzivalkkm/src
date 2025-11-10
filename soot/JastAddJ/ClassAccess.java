// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.ArrayList;
import java.util.Iterator;
import soot.Value;
import soot.jimple.NullConstant;

// Referenced classes of package soot.JastAddJ:
//            Access, FieldDeclaration, StringLiteral, GenericClassDecl, 
//            TypeDecl, ASTNode, Expr, SimpleSet, 
//            Body, MethodDecl, NameType

public class ClassAccess extends Access
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ClassAccess clone()
        throws CloneNotSupportedException
    {
        ClassAccess node = (ClassAccess)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ClassAccess copy()
    {
        try
        {
            ClassAccess node = clone();
            node.parent = null;
            if(children != null)
                node.children = (ASTNode[])(ASTNode[])children.clone();
            return node;
        }
        catch(CloneNotSupportedException e)
        {
            throw new Error((new StringBuilder()).append("Error: clone not supported for ").append(getClass().getName()).toString());
        }
    }

    public ClassAccess fullCopy()
    {
        ClassAccess tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
            {
                ASTNode child = children[i];
                if(child != null)
                {
                    child = child.fullCopy();
                    tree.setChild(child, i);
                }
            }

        }
        return tree;
    }

    public void nameCheck()
    {
        if(isQualified() && !qualifier().isTypeAccess())
            error("class literal may only contain type names");
    }

    public void toString(StringBuffer s)
    {
        s.append("class");
    }

    public void transformation()
    {
        super.transformation();
        if(isQualified() && qualifier().type().isReferenceType())
        {
            hostType().topLevelType().createStaticClassMethod();
            FieldDeclaration fielddeclaration = hostType().topLevelType().createStaticClassField(prevExpr().type().referenceClassFieldName());
        }
    }

    public Value eval(Body b)
    {
        if(prevExpr().type().isPrimitiveType() || prevExpr().type().isVoid())
        {
            TypeDecl typeDecl = lookupType("java.lang", prevExpr().type().primitiveClassName());
            SimpleSet c = typeDecl.memberFields("TYPE");
            FieldDeclaration f = (FieldDeclaration)c.iterator().next();
            return b.newStaticFieldRef(f.sootRef(), this);
        } else
        {
            FieldDeclaration f = hostType().topLevelType().createStaticClassField(prevExpr().type().referenceClassFieldName());
            MethodDecl m = hostType().topLevelType().createStaticClassMethod();
            soot.jimple.Stmt next_label = b.newLabel();
            soot.jimple.Stmt end_label = b.newLabel();
            soot.Local result = b.newTemp(type().getSootType());
            soot.Local ref = asLocal(b, b.newStaticFieldRef(f.sootRef(), this));
            b.setLine(this);
            b.add(b.newIfStmt(b.newNeExpr(ref, NullConstant.v(), this), next_label, this));
            ArrayList list = new ArrayList();
            list.add((new StringLiteral(prevExpr().type().jvmName())).eval(b));
            soot.Local l = asLocal(b, b.newStaticInvokeExpr(m.sootRef(), list, this));
            b.setLine(this);
            b.add(b.newAssignStmt(b.newStaticFieldRef(f.sootRef(), this), l, this));
            b.setLine(this);
            b.add(b.newAssignStmt(result, l, this));
            b.add(b.newGotoStmt(end_label, this));
            b.addLabel(next_label);
            b.add(b.newAssignStmt(result, b.newStaticFieldRef(f.sootRef(), this), this));
            b.addLabel(end_label);
            return result;
        }
    }

    public ClassAccess()
    {
        type_computed = false;
    }

    public void init$Children()
    {
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    private TypeDecl refined_TypeAnalysis_ClassAccess_type()
    {
        return lookupType("java.lang", "Class");
    }

    public boolean isClassAccess()
    {
        ASTNode.State state = state();
        return true;
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.TYPE_NAME;
    }

    public TypeDecl type()
    {
        if(type_computed)
            return type_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        type_value = type_compute();
        if(isFinal && num == state().boundariesCrossed)
            type_computed = true;
        return type_value;
    }

    private TypeDecl type_compute()
    {
        GenericClassDecl d = (GenericClassDecl)refined_TypeAnalysis_ClassAccess_type();
        TypeDecl type = qualifier().type();
        if(type.isPrimitiveType())
            type = type.boxed();
        ArrayList list = new ArrayList();
        list.add(type);
        return d.lookupParTypeDecl(list);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Access clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Expr clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ASTNode fullCopy()
    {
        return fullCopy();
    }

    public volatile ASTNode copy()
    {
        return copy();
    }

    public volatile ASTNode clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Symbol clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    protected boolean type_computed;
    protected TypeDecl type_value;
}
