// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            Access, TypeDecl, AbstractDot, ParTypeAccess, 
//            ImportDecl, GenericTypeDecl, TypeVariable, ASTNode, 
//            SimpleSet, List, Expr, NameType

public class TypeAccess extends Access
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        decls_computed = false;
        decls_value = null;
        decl_computed = false;
        decl_value = null;
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public TypeAccess clone()
        throws CloneNotSupportedException
    {
        TypeAccess node = (TypeAccess)super.clone();
        node.decls_computed = false;
        node.decls_value = null;
        node.decl_computed = false;
        node.decl_value = null;
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public TypeAccess copy()
    {
        try
        {
            TypeAccess node = clone();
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

    public TypeAccess fullCopy()
    {
        TypeAccess tree = copy();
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

    public void accessControl()
    {
        super.accessControl();
        TypeDecl hostType = hostType();
        if(hostType != null && !hostType.isUnknown() && !type().accessibleFrom(hostType))
            error((new StringBuilder()).append("").append(this).append(" in ").append(hostType().fullName()).append(" can not access type ").append(type().fullName()).toString());
        else
        if((hostType == null || hostType.isUnknown()) && !type().accessibleFromPackage(hostPackage()))
            error((new StringBuilder()).append("").append(this).append(" can not access type ").append(type().fullName()).toString());
    }

    public void nameCheck()
    {
        if(isQualified() && !qualifier().isTypeAccess() && !qualifier().isPackageAccess())
            error((new StringBuilder()).append("can not access the type named ").append(decl().typeName()).append(" in this context").toString());
        if(decls().isEmpty())
            error((new StringBuilder()).append("no visible type named ").append(typeName()).toString());
        if(decls().size() > 1)
        {
            StringBuffer s = new StringBuffer();
            s.append((new StringBuilder()).append("several types named ").append(name()).append(":").toString());
            TypeDecl t;
            for(Iterator iter = decls().iterator(); iter.hasNext(); s.append((new StringBuilder()).append(" ").append(t.typeName()).toString()))
                t = (TypeDecl)iter.next();

            error(s.toString());
        }
    }

    public TypeAccess(String name, int start, int end)
    {
        this(name);
        this.start = IDstart = start;
        this.end = IDend = end;
    }

    public TypeAccess(String typeName)
    {
        this("", typeName);
    }

    public void toString(StringBuffer s)
    {
        if(decl().isReferenceType())
            s.append(nameWithPackage());
        else
            s.append(decl().name());
    }

    public void checkModifiers()
    {
        if(decl().isDeprecated() && !withinDeprecatedAnnotation() && (hostType() == null || hostType().topLevelType() != decl().topLevelType()) && !withinSuppressWarnings("deprecation"))
            warning((new StringBuilder()).append(decl().typeName()).append(" has been deprecated").toString());
    }

    public boolean isRaw()
    {
        ASTNode parent;
        for(parent = getParent(); parent instanceof AbstractDot; parent = parent.getParent());
        if(parent instanceof ParTypeAccess)
            return false;
        return !(parent instanceof ImportDecl);
    }

    public void typeCheck()
    {
        TypeDecl type = type();
        if(type.isRawType() && type.isNestedType() && type.enclosingType().isParameterizedType() && !type.enclosingType().isRawType())
            error("Can not access a member type of a paramterized type as a raw type");
    }

    public void transformation()
    {
        super.transformation();
        if(type().elementType().isNestedType() && hostType() != null)
            hostType().addUsedNestedType(type().elementType());
    }

    public TypeAccess()
    {
        decls_computed = false;
        decl_computed = false;
        type_computed = false;
    }

    public void init$Children()
    {
    }

    public TypeAccess(String p0, String p1)
    {
        decls_computed = false;
        decl_computed = false;
        type_computed = false;
        setPackage(p0);
        setID(p1);
    }

    public TypeAccess(Symbol p0, Symbol p1)
    {
        decls_computed = false;
        decl_computed = false;
        type_computed = false;
        setPackage(p0);
        setID(p1);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setPackage(String value)
    {
        tokenString_Package = value;
    }

    public void setPackage(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setPackage is only valid for String lexemes");
        } else
        {
            tokenString_Package = (String)symbol.value;
            Packagestart = symbol.getStart();
            Packageend = symbol.getEnd();
            return;
        }
    }

    public String getPackage()
    {
        return tokenString_Package == null ? "" : tokenString_Package;
    }

    public void setID(String value)
    {
        tokenString_ID = value;
    }

    public void setID(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setID is only valid for String lexemes");
        } else
        {
            tokenString_ID = (String)symbol.value;
            IDstart = symbol.getStart();
            IDend = symbol.getEnd();
            return;
        }
    }

    public String getID()
    {
        return tokenString_ID == null ? "" : tokenString_ID;
    }

    private TypeDecl refined_TypeScopePropagation_TypeAccess_decl()
    {
        SimpleSet decls = decls();
        if(decls.size() == 1)
            return (TypeDecl)decls.iterator().next();
        else
            return unknownType();
    }

    public SimpleSet decls()
    {
        if(decls_computed)
            return decls_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decls_value = decls_compute();
        if(isFinal && num == state().boundariesCrossed)
            decls_computed = true;
        return decls_value;
    }

    private SimpleSet decls_compute()
    {
        if(packageName().equals(""))
            return lookupType(name());
        TypeDecl typeDecl = lookupType(packageName(), name());
        if(typeDecl != null)
            return SimpleSet.emptySet.add(typeDecl);
        else
            return SimpleSet.emptySet;
    }

    public TypeDecl decl()
    {
        if(decl_computed)
            return decl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decl_value = decl_compute();
        if(isFinal && num == state().boundariesCrossed)
            decl_computed = true;
        return decl_value;
    }

    private TypeDecl decl_compute()
    {
        TypeDecl decl = refined_TypeScopePropagation_TypeAccess_decl();
        if((decl instanceof GenericTypeDecl) && isRaw())
            return ((GenericTypeDecl)decl).lookupParTypeDecl(new ArrayList());
        else
            return decl;
    }

    public SimpleSet qualifiedLookupVariable(String name)
    {
        ASTNode.State state = state();
        if(type().accessibleFrom(hostType()))
        {
            SimpleSet c = type().memberFields(name);
            c = keepAccessibleFields(c);
            if(type().isClassDecl() && c.size() == 1)
                c = removeInstanceVariables(c);
            return c;
        } else
        {
            return SimpleSet.emptySet;
        }
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getPackage()).append(", ").append(getID()).append("]").toString();
    }

    public String name()
    {
        ASTNode.State state = state();
        return getID();
    }

    public String packageName()
    {
        ASTNode.State state = state();
        return getPackage();
    }

    public String nameWithPackage()
    {
        ASTNode.State state = state();
        return getPackage().equals("") ? name() : (new StringBuilder()).append(getPackage()).append(".").append(name()).toString();
    }

    public String typeName()
    {
        ASTNode.State state = state();
        return isQualified() ? (new StringBuilder()).append(qualifier().typeName()).append(".").append(name()).toString() : nameWithPackage();
    }

    public boolean isTypeAccess()
    {
        ASTNode.State state = state();
        return true;
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.PACKAGE_OR_TYPE_NAME;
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
        return decl();
    }

    public boolean staticContextQualifier()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean usesTypeVariable()
    {
        ASTNode.State state = state();
        return decl().usesTypeVariable() || super.usesTypeVariable();
    }

    public Access substituted(Collection original, List substitution)
    {
        ASTNode.State state = state();
        TypeDecl decl = decl();
        int i = 0;
        for(Iterator iterator = original.iterator(); iterator.hasNext();)
        {
            TypeVariable typeVar = (TypeVariable)iterator.next();
            if(typeVar == decl)
                return new TypeAccess(((TypeVariable)substitution.getChild(i)).getID());
            i++;
        }

        return super.substituted(original, substitution);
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

    protected String tokenString_Package;
    public int Packagestart;
    public int Packageend;
    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected boolean decls_computed;
    protected SimpleSet decls_value;
    protected boolean decl_computed;
    protected TypeDecl decl_value;
    protected boolean type_computed;
    protected TypeDecl type_value;
}
