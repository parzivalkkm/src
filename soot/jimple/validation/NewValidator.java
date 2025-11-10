// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewValidator.java

package soot.jimple.validation;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.BriefUnitGraph;
import soot.toolkits.graph.UnitGraph;
import soot.validation.BodyValidator;
import soot.validation.ValidationException;

public final class NewValidator extends Enum
    implements BodyValidator
{

    public static NewValidator[] values()
    {
        return (NewValidator[])$VALUES.clone();
    }

    public static NewValidator valueOf(String name)
    {
        return (NewValidator)Enum.valueOf(soot/jimple/validation/NewValidator, name);
    }

    private NewValidator(String s, int i)
    {
        super(s, i);
    }

    public static NewValidator v()
    {
        return INSTANCE;
    }

    public void validate(Body body, List exceptions)
    {
        UnitGraph g = new BriefUnitGraph(body);
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt assign = (AssignStmt)u;
                if(assign.getRightOp() instanceof NewExpr)
                {
                    if(!(assign.getLeftOp().getType() instanceof RefType))
                    {
                        exceptions.add(new ValidationException(u, "A new-expression must be used on reference type locals", String.format("Body of method %s contains a new-expression, which is assigned to a non-reference local", new Object[] {
                            body.getMethod().getSignature()
                        })));
                        return;
                    }
                    checkForInitializerOnPath(g, assign, exceptions);
                }
            }
        } while(true);
    }

    private boolean checkForInitializerOnPath(UnitGraph g, AssignStmt newStmt, List exception)
    {
        List workList = new ArrayList();
        Set doneSet = new HashSet();
        workList.add(newStmt);
        Set aliasingLocals = new HashSet();
        aliasingLocals.add((Local)newStmt.getLeftOp());
label0:
        do
        {
            Stmt curStmt;
label1:
            {
                if(workList.isEmpty())
                    break label0;
                curStmt = (Stmt)workList.remove(0);
                if(!doneSet.add(curStmt))
                    continue;
                if(newStmt.equals(curStmt))
                    break label1;
                if(curStmt.containsInvokeExpr())
                {
                    InvokeExpr expr = curStmt.getInvokeExpr();
                    if(expr.getMethod().isConstructor())
                    {
                        if(!(expr instanceof SpecialInvokeExpr))
                        {
                            exception.add(new ValidationException(curStmt, "<init> method calls may only be used with specialinvoke."));
                            return true;
                        }
                        if(!(curStmt instanceof InvokeStmt))
                        {
                            exception.add(new ValidationException(curStmt, "<init> methods may only be called with invoke statements."));
                            return true;
                        }
                        SpecialInvokeExpr invoke = (SpecialInvokeExpr)expr;
                        if(aliasingLocals.contains(invoke.getBase()))
                            continue;
                    }
                }
                boolean creatingAlias = false;
                if(curStmt instanceof AssignStmt)
                {
                    AssignStmt assignCheck = (AssignStmt)curStmt;
                    if(aliasingLocals.contains(assignCheck.getRightOp()) && (assignCheck.getLeftOp() instanceof Local))
                    {
                        aliasingLocals.add((Local)assignCheck.getLeftOp());
                        creatingAlias = true;
                    }
                    Local originalLocal = (Local)aliasingLocals.iterator().next();
                    if(originalLocal.equals(assignCheck.getLeftOp()))
                        continue;
                    aliasingLocals.remove(assignCheck.getLeftOp());
                }
                if(creatingAlias)
                    break label1;
                Iterator iterator = curStmt.getUseBoxes().iterator();
                Value used;
                do
                {
                    if(!iterator.hasNext())
                        break label1;
                    ValueBox box = (ValueBox)iterator.next();
                    used = box.getValue();
                } while(!aliasingLocals.contains(used));
                exception.add(new ValidationException(newStmt, String.format("There is a path from '%s' to the usage '%s' where <init> does not get called in between.", new Object[] {
                    newStmt, curStmt
                })));
                return false;
            }
            List successors = g.getSuccsOf(curStmt);
            if(successors.isEmpty() && MUST_CALL_CONSTRUCTOR_BEFORE_RETURN)
            {
                exception.add(new ValidationException(newStmt, String.format("There is a path from '%s' to the usage '%s' where <init> does not get called in between.", new Object[] {
                    newStmt, curStmt
                })));
                return false;
            }
            workList.addAll(successors);
        } while(true);
        return true;
    }

    public boolean isBasicValidator()
    {
        return false;
    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final NewValidator INSTANCE;
    private static final String errorMsg = "There is a path from '%s' to the usage '%s' where <init> does not get called in between.";
    public static boolean MUST_CALL_CONSTRUCTOR_BEFORE_RETURN = false;
    private static final NewValidator $VALUES[];

    static 
    {
        INSTANCE = new NewValidator("INSTANCE", 0);
        $VALUES = (new NewValidator[] {
            INSTANCE
        });
    }
}
