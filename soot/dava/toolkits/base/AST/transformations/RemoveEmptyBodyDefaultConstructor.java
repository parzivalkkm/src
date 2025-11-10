// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RemoveEmptyBodyDefaultConstructor.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.internal.AST.ASTMethodNode;
import soot.dava.internal.AST.ASTNode;
import soot.jimple.InstanceInvokeExpr;
import soot.util.Chain;

public class RemoveEmptyBodyDefaultConstructor
{

    public RemoveEmptyBodyDefaultConstructor()
    {
    }

    public static void checkAndRemoveDefault(SootClass s)
    {
        debug((new StringBuilder()).append("\n\nRemoveEmptyBodyDefaultConstructor----").append(s.getName()).toString());
        List methods = s.getMethods();
        Iterator it = methods.iterator();
        List constructors = new ArrayList();
        do
        {
            if(!it.hasNext())
                break;
            SootMethod method = (SootMethod)it.next();
            debug((new StringBuilder()).append("method name is").append(method.getName()).toString());
            if(method.getName().indexOf("<init>") > -1)
                constructors.add(method);
        } while(true);
        if(constructors.size() != 1)
        {
            debug("class has more than one constructors cant do anything");
            return;
        }
        SootMethod constructor = (SootMethod)constructors.get(0);
        if(constructor.getParameterCount() != 0)
        {
            debug("constructor is not the default constructor");
            return;
        }
        debug("Check that the body is empty....and call to super contains no arguments and delete");
        if(!constructor.hasActiveBody())
        {
            debug("No active body found for the default constructor");
            return;
        }
        if(!constructor.isPublic())
        {
            debug("Default constructor is not public.");
            return;
        }
        Body body = constructor.getActiveBody();
        Chain units = ((DavaBody)body).getUnits();
        if(units.size() != 1)
        {
            debug(" DavaBody AST does not have single root");
            return;
        }
        ASTNode AST = (ASTNode)units.getFirst();
        if(!(AST instanceof ASTMethodNode))
            throw new RuntimeException("Starting node of DavaBody AST is not an ASTMethodNode");
        ASTMethodNode methodNode = (ASTMethodNode)AST;
        debug("got methodnode check body is empty and super has nothing in it");
        List subBodies = methodNode.get_SubBodies();
        if(subBodies.size() != 1)
        {
            debug("Method node does not have one subBody!!!");
            return;
        }
        List methodBody = (List)subBodies.get(0);
        if(methodBody.size() != 0)
        {
            debug("Method body size is greater than 1 so cant do nothing");
            return;
        }
        debug("Method body is empty...check super call is empty");
        if(((DavaBody)body).get_ConstructorExpr().getArgCount() != 0)
        {
            debug("call to super not empty");
            return;
        } else
        {
            debug("REMOVE METHOD");
            s.removeMethod(constructor);
            return;
        }
    }

    public static void debug(String debug)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append("DEBUG: ").append(debug).toString());
    }

    public static boolean DEBUG = false;

}
