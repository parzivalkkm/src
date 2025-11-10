// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTMethodNode.java

package soot.dava.internal.AST;

import java.util.*;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.DavaUnitPrinter;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DVariableDeclarationStmt;
import soot.dava.toolkits.base.AST.ASTAnalysis;
import soot.dava.toolkits.base.AST.analysis.Analysis;
import soot.dava.toolkits.base.renamer.RemoveFullyQualifiedName;
import soot.jimple.InstanceInvokeExpr;
import soot.jimple.Stmt;
import soot.util.*;

// Referenced classes of package soot.dava.internal.AST:
//            ASTNode, ASTStatementSequenceNode

public class ASTMethodNode extends ASTNode
{

    public ASTStatementSequenceNode getDeclarations()
    {
        return declarations;
    }

    public void setDeclarations(ASTStatementSequenceNode decl)
    {
        declarations = decl;
    }

    public void setDavaBody(DavaBody bod)
    {
        davaBody = bod;
    }

    public DavaBody getDavaBody()
    {
        return davaBody;
    }

    public void storeLocals(Body OrigBody)
    {
        if(!(OrigBody instanceof DavaBody))
            throw new RuntimeException("Only DavaBodies should invoke this method");
        davaBody = (DavaBody)OrigBody;
        Map typeToLocals = new DeterministicHashMap(OrigBody.getLocalCount() * 2 + 1, 0.7F);
        HashSet params = new HashSet();
        params.addAll(davaBody.get_ParamMap().values());
        params.addAll(davaBody.get_CaughtRefs());
        HashSet thisLocals = davaBody.get_ThisLocals();
        Iterator localIt = OrigBody.getLocals().iterator();
        do
        {
            if(!localIt.hasNext())
                break;
            Local local = (Local)localIt.next();
            if(!params.contains(local) && !thisLocals.contains(local))
            {
                Type t = local.getType();
                String typeName = t.toString();
                List localList;
                if(typeToLocals.containsKey(t))
                {
                    localList = (List)typeToLocals.get(t);
                } else
                {
                    localList = new ArrayList();
                    typeToLocals.put(t, localList);
                }
                localList.add(local);
            }
        } while(true);
        List statementSequence = new ArrayList();
        AugmentedStmt as;
        for(Iterator typeIt = typeToLocals.keySet().iterator(); typeIt.hasNext(); statementSequence.add(as))
        {
            Type typeObject = (Type)typeIt.next();
            String type = typeObject.toString();
            DVariableDeclarationStmt varStmt = null;
            varStmt = new DVariableDeclarationStmt(typeObject, davaBody);
            List localList = (List)typeToLocals.get(typeObject);
            Local element;
            for(Iterator iterator = localList.iterator(); iterator.hasNext(); varStmt.addLocal(element))
                element = (Local)iterator.next();

            as = new AugmentedStmt(varStmt);
        }

        declarations = new ASTStatementSequenceNode(statementSequence);
        body.add(0, declarations);
        subBodies = new ArrayList();
        subBodies.add(body);
    }

    public ASTMethodNode(List body)
    {
        dontPrintLocals = new ArrayList();
        this.body = body;
        subBodies.add(body);
    }

    public List getDeclaredLocals()
    {
        List toReturn = new ArrayList();
        Iterator iterator = this.declarations.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            if(s instanceof DVariableDeclarationStmt)
            {
                DVariableDeclarationStmt varStmt = (DVariableDeclarationStmt)s;
                List declarations = varStmt.getDeclarations();
                Iterator decIt = declarations.iterator();
                while(decIt.hasNext()) 
                    toReturn.add(decIt.next());
            }
        } while(true);
        return toReturn;
    }

    public void removeDeclaredLocal(Local local)
    {
label0:
        {
            Stmt s = null;
            Iterator iterator = this.declarations.getStatements().iterator();
            DVariableDeclarationStmt varStmt;
            boolean foundIt;
label1:
            do
            {
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    AugmentedStmt as = (AugmentedStmt)iterator.next();
                    s = as.get_Stmt();
                } while(!(s instanceof DVariableDeclarationStmt));
                varStmt = (DVariableDeclarationStmt)s;
                List declarations = varStmt.getDeclarations();
                Iterator decIt = declarations.iterator();
                foundIt = false;
                Local temp;
                do
                {
                    if(!decIt.hasNext())
                        continue label1;
                    temp = (Local)decIt.next();
                } while(temp.getName().compareTo(local.getName()) != 0);
                foundIt = true;
            } while(!foundIt);
            varStmt.removeLocal(local);
        }
        List newSequence = new ArrayList();
        Iterator iterator1 = this.declarations.getStatements().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator1.next();
            Stmt s = as.get_Stmt();
            if(s instanceof DVariableDeclarationStmt)
            {
                DVariableDeclarationStmt varStmt = (DVariableDeclarationStmt)s;
                if(varStmt.getDeclarations().size() != 0)
                    newSequence.add(as);
            }
        } while(true);
        this.declarations.setStatements(newSequence);
    }

    public void replaceBody(List body)
    {
        this.body = body;
        subBodies = new ArrayList();
        subBodies.add(body);
    }

    public Object clone()
    {
        ASTMethodNode toReturn = new ASTMethodNode(body);
        toReturn.setDeclarations((ASTStatementSequenceNode)declarations.clone());
        toReturn.setDontPrintLocals(dontPrintLocals);
        return toReturn;
    }

    public void setDontPrintLocals(List list)
    {
        dontPrintLocals = list;
    }

    public void addToDontPrintLocalsList(Local toAdd)
    {
        dontPrintLocals.add(toAdd);
    }

    public void perform_Analysis(ASTAnalysis a)
    {
        perform_AnalysisOnSubBodies(a);
    }

    public void toString(UnitPrinter up)
    {
        if(!(up instanceof DavaUnitPrinter))
            throw new RuntimeException("Only DavaUnitPrinter should be used to print DavaBody");
        DavaUnitPrinter dup = (DavaUnitPrinter)up;
        if(davaBody != null)
        {
            InstanceInvokeExpr constructorExpr = davaBody.get_ConstructorExpr();
            if(constructorExpr != null)
            {
                boolean printCloseBrace = true;
                if(davaBody.getMethod().getDeclaringClass().getName().equals(constructorExpr.getMethodRef().declaringClass().toString()))
                    dup.printString("        this(");
                else
                if(constructorExpr.getArgCount() > 0)
                    dup.printString("        super(");
                else
                    printCloseBrace = false;
                Iterator ait = constructorExpr.getArgs().iterator();
                do
                {
                    if(!ait.hasNext())
                        break;
                    Object arg = ait.next();
                    if(arg instanceof Value)
                    {
                        dup.noIndent();
                        ((Value)arg).toString(dup);
                    } else
                    {
                        dup.printString(arg.toString());
                    }
                    if(ait.hasNext())
                        dup.printString(", ");
                } while(true);
                if(printCloseBrace)
                    dup.printString(");\n");
            }
            up.newline();
        }
        printDeclarationsFollowedByBody(up, body);
    }

    public void printDeclarationsFollowedByBody(UnitPrinter up, List body)
    {
        Iterator iterator = declarations.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Unit u = as.get_Stmt();
            if(u instanceof DVariableDeclarationStmt)
            {
                DVariableDeclarationStmt declStmt = (DVariableDeclarationStmt)u;
                List localDeclarations = declStmt.getDeclarations();
                boolean shouldContinue = false;
                Iterator declsIt = localDeclarations.iterator();
                do
                {
                    if(!declsIt.hasNext())
                        break;
                    if(dontPrintLocals.contains(declsIt.next()))
                        continue;
                    shouldContinue = true;
                    break;
                } while(true);
                if(shouldContinue && localDeclarations.size() != 0)
                {
                    if(!(up instanceof DavaUnitPrinter))
                        throw new RuntimeException("DavaBody should always be printed using the DavaUnitPrinter");
                    DavaUnitPrinter dup = (DavaUnitPrinter)up;
                    dup.startUnit(u);
                    String type = declStmt.getType().toString();
                    if(type.equals("null_type"))
                    {
                        dup.printString("Object");
                    } else
                    {
                        IterableSet importSet = davaBody.getImportList();
                        if(!importSet.contains(type))
                            davaBody.addToImportList(type);
                        type = RemoveFullyQualifiedName.getReducedName(davaBody.getImportList(), type, declStmt.getType());
                        dup.printString(type);
                    }
                    dup.printString(" ");
                    int number = 0;
                    Iterator decIt = localDeclarations.iterator();
                    do
                    {
                        if(!decIt.hasNext())
                            break;
                        Local tempDec = (Local)decIt.next();
                        if(!dontPrintLocals.contains(tempDec))
                        {
                            if(number != 0)
                                dup.printString(", ");
                            number++;
                            dup.printString(tempDec.getName());
                        }
                    } while(true);
                    up.literal(";");
                    up.endUnit(u);
                    up.newline();
                }
                continue;
            }
            up.startUnit(u);
            u.toString(up);
            up.literal(";");
            up.endUnit(u);
            up.newline();
        } while(true);
        boolean printed = false;
        if(body.size() > 0)
        {
            ASTNode firstNode = (ASTNode)body.get(0);
            if(firstNode instanceof ASTStatementSequenceNode)
            {
                List tempstmts = ((ASTStatementSequenceNode)firstNode).getStatements();
                if(tempstmts.size() != 0)
                {
                    AugmentedStmt tempas = (AugmentedStmt)tempstmts.get(0);
                    Stmt temps = tempas.get_Stmt();
                    if(temps instanceof DVariableDeclarationStmt)
                    {
                        printed = true;
                        body_toString(up, body.subList(1, body.size()));
                    }
                }
            }
        }
        if(!printed)
            body_toString(up, body);
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        if(davaBody != null)
        {
            InstanceInvokeExpr constructorExpr = davaBody.get_ConstructorExpr();
            if(constructorExpr != null)
            {
                if(davaBody.getMethod().getDeclaringClass().getName().equals(constructorExpr.getMethodRef().declaringClass().toString()))
                    b.append("        this(");
                else
                    b.append("        super(");
                boolean isFirst = true;
                for(Iterator iterator = constructorExpr.getArgs().iterator(); iterator.hasNext();)
                {
                    Value val = (Value)iterator.next();
                    if(!isFirst)
                        b.append(", ");
                    b.append(val.toString());
                    isFirst = false;
                }

                b.append(");\n\n");
            }
        }
        b.append(body_toString(body));
        return b.toString();
    }

    public void apply(Analysis a)
    {
        a.caseASTMethodNode(this);
    }

    private List body;
    private DavaBody davaBody;
    private ASTStatementSequenceNode declarations;
    private List dontPrintLocals;
}
