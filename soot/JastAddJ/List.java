// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   List.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, Access, VariableArityParameterDeclaration, VariableArityParameterDeclarationSubstituted, 
//            ParameterDeclaration, ParameterDeclarationSubstituted, ClassDecl, AnonymousDecl, 
//            Modifiers, Modifier, ConstructorDecl, Opt, 
//            Block, TypeDecl, Parameterization

public class List extends ASTNode
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public List clone()
        throws CloneNotSupportedException
    {
        List node = (List)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public List copy()
    {
        try
        {
            List node = clone();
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

    public List fullCopy()
    {
        List tree = copy();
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

    public List substitute(Parameterization parTypeDecl)
    {
        List list = new List();
        for(int i = 0; i < getNumChild(); i++)
        {
            ASTNode node = getChild(i);
            if(node instanceof Access)
            {
                Access a = (Access)node;
                list.add(a.type().substitute(parTypeDecl));
                continue;
            }
            if(node instanceof VariableArityParameterDeclaration)
            {
                VariableArityParameterDeclaration p = (VariableArityParameterDeclaration)node;
                list.add(new VariableArityParameterDeclarationSubstituted(p.getModifiers().fullCopy(), p.getTypeAccess().type().substituteParameterType(parTypeDecl), p.getID(), p));
                continue;
            }
            if(node instanceof ParameterDeclaration)
            {
                ParameterDeclaration p = (ParameterDeclaration)node;
                list.add(new ParameterDeclarationSubstituted(p.getModifiers().fullCopy(), p.type().substituteParameterType(parTypeDecl), p.getID(), p));
            } else
            {
                throw new Error((new StringBuilder()).append("Can only substitute lists of access nodes but node number ").append(i).append(" is of type ").append(node.getClass().getName()).toString());
            }
        }

        return list;
    }

    public List()
    {
        list$touched = true;
    }

    public void init$Children()
    {
    }

    public List add(ASTNode node)
    {
        addChild(node);
        return this;
    }

    public void insertChild(ASTNode node, int i)
    {
        list$touched = true;
        super.insertChild(node, i);
    }

    public void addChild(ASTNode node)
    {
        list$touched = true;
        super.addChild(node);
    }

    public void removeChild(int i)
    {
        list$touched = true;
        super.removeChild(i);
    }

    public int getNumChild()
    {
        if(list$touched)
        {
            for(int i = 0; i < getNumChildNoTransform(); i++)
                getChild(i);

            list$touched = false;
        }
        return getNumChildNoTransform();
    }

    public boolean mayHaveRewrite()
    {
        return true;
    }

    public boolean requiresDefaultConstructor()
    {
        ASTNode.State state = state();
        if(getParent() instanceof ClassDecl)
        {
            ClassDecl c = (ClassDecl)getParent();
            return c.noConstructor() && c.getBodyDeclListNoTransform() == this && !(c instanceof AnonymousDecl);
        } else
        {
            return false;
        }
    }

    public boolean definesLabel()
    {
        ASTNode.State state = state();
        return getParent().definesLabel();
    }

    public ASTNode rewriteTo()
    {
        if(list$touched)
        {
            for(int i = 0; i < getNumChildNoTransform(); i++)
                getChild(i);

            list$touched = false;
            return this;
        }
        if(requiresDefaultConstructor())
        {
            state().duringImplicitConstructor++;
            ASTNode result = rewriteRule0();
            state().duringImplicitConstructor--;
            return result;
        } else
        {
            return super.rewriteTo();
        }
    }

    private List rewriteRule0()
    {
        ClassDecl c = (ClassDecl)getParent();
        Modifiers m = new Modifiers();
        if(c.isPublic())
            m.addModifier(new Modifier("public"));
        else
        if(c.isProtected())
            m.addModifier(new Modifier("protected"));
        else
        if(c.isPrivate())
            m.addModifier(new Modifier("private"));
        ConstructorDecl constructor = new ConstructorDecl(m, c.name(), new List(), new List(), new Opt(), new Block());
        constructor.setDefaultConstructor();
        c.addBodyDecl(constructor);
        return this;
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

    private boolean list$touched;
}
