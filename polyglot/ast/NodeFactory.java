// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeFactory.java

package polyglot.ast;

import java.util.List;
import polyglot.types.*;
import polyglot.util.Position;

// Referenced classes of package polyglot.ast:
//            Assign, Binary, Branch, ConstructorCall, 
//            FloatLit, Import, IntLit, Special, 
//            Unary, Disamb, AmbExpr, AmbReceiver, 
//            Prefix, AmbQualifierNode, QualifierNode, AmbPrefix, 
//            AmbTypeNode, TypeNode, ArrayTypeNode, CanonicalTypeNode, 
//            Expr, ArrayAccess, ArrayInit, Assert, 
//            Local, LocalAssign, Field, FieldAssign, 
//            ArrayAccessAssign, AmbAssign, Block, Stmt, 
//            SwitchBlock, BooleanLit, Call, Receiver, 
//            Case, Cast, Formal, Catch, 
//            CharLit, ClassBody, ClassDecl, ClassLit, 
//            Conditional, ConstructorDecl, FieldDecl, Do, 
//            Empty, Eval, For, If, 
//            Initializer, Instanceof, Labeled, LocalClassDecl, 
//            LocalDecl, MethodDecl, New, NewArray, 
//            NullLit, Return, SourceCollection, SourceFile, 
//            PackageNode, StringLit, Switch, Synchronized, 
//            Throw, Try, While

public interface NodeFactory
{

    public abstract Disamb disamb();

    public abstract AmbExpr AmbExpr(Position position, String s);

    public abstract AmbReceiver AmbReceiver(Position position, String s);

    public abstract AmbReceiver AmbReceiver(Position position, Prefix prefix, String s);

    public abstract AmbQualifierNode AmbQualifierNode(Position position, String s);

    public abstract AmbQualifierNode AmbQualifierNode(Position position, QualifierNode qualifiernode, String s);

    public abstract AmbPrefix AmbPrefix(Position position, String s);

    public abstract AmbPrefix AmbPrefix(Position position, Prefix prefix, String s);

    public abstract AmbTypeNode AmbTypeNode(Position position, String s);

    public abstract AmbTypeNode AmbTypeNode(Position position, QualifierNode qualifiernode, String s);

    public abstract ArrayTypeNode ArrayTypeNode(Position position, TypeNode typenode);

    public abstract CanonicalTypeNode CanonicalTypeNode(Position position, Type type);

    public abstract ArrayAccess ArrayAccess(Position position, Expr expr, Expr expr1);

    public abstract ArrayInit ArrayInit(Position position);

    public abstract ArrayInit ArrayInit(Position position, List list);

    public abstract Assert Assert(Position position, Expr expr);

    public abstract Assert Assert(Position position, Expr expr, Expr expr1);

    public abstract Assign Assign(Position position, Expr expr, Assign.Operator operator, Expr expr1);

    public abstract LocalAssign LocalAssign(Position position, Local local, Assign.Operator operator, Expr expr);

    public abstract FieldAssign FieldAssign(Position position, Field field, Assign.Operator operator, Expr expr);

    public abstract ArrayAccessAssign ArrayAccessAssign(Position position, ArrayAccess arrayaccess, Assign.Operator operator, Expr expr);

    public abstract AmbAssign AmbAssign(Position position, Expr expr, Assign.Operator operator, Expr expr1);

    public abstract Binary Binary(Position position, Expr expr, Binary.Operator operator, Expr expr1);

    public abstract Block Block(Position position);

    public abstract Block Block(Position position, Stmt stmt);

    public abstract Block Block(Position position, Stmt stmt, Stmt stmt1);

    public abstract Block Block(Position position, Stmt stmt, Stmt stmt1, Stmt stmt2);

    public abstract Block Block(Position position, Stmt stmt, Stmt stmt1, Stmt stmt2, Stmt stmt3);

    public abstract Block Block(Position position, List list);

    public abstract SwitchBlock SwitchBlock(Position position, List list);

    public abstract BooleanLit BooleanLit(Position position, boolean flag);

    public abstract Branch Break(Position position);

    public abstract Branch Break(Position position, String s);

    public abstract Branch Continue(Position position);

    public abstract Branch Continue(Position position, String s);

    public abstract Branch Branch(Position position, Branch.Kind kind);

    public abstract Branch Branch(Position position, Branch.Kind kind, String s);

    public abstract Call Call(Position position, String s);

    public abstract Call Call(Position position, String s, Expr expr);

    public abstract Call Call(Position position, String s, Expr expr, Expr expr1);

    public abstract Call Call(Position position, String s, Expr expr, Expr expr1, Expr expr2);

    public abstract Call Call(Position position, String s, Expr expr, Expr expr1, Expr expr2, Expr expr3);

    public abstract Call Call(Position position, String s, List list);

    public abstract Call Call(Position position, Receiver receiver, String s);

    public abstract Call Call(Position position, Receiver receiver, String s, Expr expr);

    public abstract Call Call(Position position, Receiver receiver, String s, Expr expr, Expr expr1);

    public abstract Call Call(Position position, Receiver receiver, String s, Expr expr, Expr expr1, Expr expr2);

    public abstract Call Call(Position position, Receiver receiver, String s, Expr expr, Expr expr1, Expr expr2, Expr expr3);

    public abstract Call Call(Position position, Receiver receiver, String s, List list);

    public abstract Case Default(Position position);

    public abstract Case Case(Position position, Expr expr);

    public abstract Cast Cast(Position position, TypeNode typenode, Expr expr);

    public abstract Catch Catch(Position position, Formal formal, Block block);

    public abstract CharLit CharLit(Position position, char c);

    public abstract ClassBody ClassBody(Position position, List list);

    public abstract ClassDecl ClassDecl(Position position, Flags flags, String s, TypeNode typenode, List list, ClassBody classbody);

    public abstract ClassLit ClassLit(Position position, TypeNode typenode);

    public abstract Conditional Conditional(Position position, Expr expr, Expr expr1, Expr expr2);

    public abstract ConstructorCall ThisCall(Position position, List list);

    public abstract ConstructorCall ThisCall(Position position, Expr expr, List list);

    public abstract ConstructorCall SuperCall(Position position, List list);

    public abstract ConstructorCall SuperCall(Position position, Expr expr, List list);

    public abstract ConstructorCall ConstructorCall(Position position, ConstructorCall.Kind kind, List list);

    public abstract ConstructorCall ConstructorCall(Position position, ConstructorCall.Kind kind, Expr expr, List list);

    public abstract ConstructorDecl ConstructorDecl(Position position, Flags flags, String s, List list, List list1, Block block);

    public abstract FieldDecl FieldDecl(Position position, Flags flags, TypeNode typenode, String s);

    public abstract FieldDecl FieldDecl(Position position, Flags flags, TypeNode typenode, String s, Expr expr);

    public abstract Do Do(Position position, Stmt stmt, Expr expr);

    public abstract Empty Empty(Position position);

    public abstract Eval Eval(Position position, Expr expr);

    public abstract Field Field(Position position, String s);

    public abstract Field Field(Position position, Receiver receiver, String s);

    public abstract FloatLit FloatLit(Position position, FloatLit.Kind kind, double d);

    public abstract For For(Position position, List list, Expr expr, List list1, Stmt stmt);

    public abstract Formal Formal(Position position, Flags flags, TypeNode typenode, String s);

    public abstract If If(Position position, Expr expr, Stmt stmt);

    public abstract If If(Position position, Expr expr, Stmt stmt, Stmt stmt1);

    public abstract Import Import(Position position, Import.Kind kind, String s);

    public abstract Initializer Initializer(Position position, Flags flags, Block block);

    public abstract Instanceof Instanceof(Position position, Expr expr, TypeNode typenode);

    public abstract IntLit IntLit(Position position, IntLit.Kind kind, long l);

    public abstract Labeled Labeled(Position position, String s, Stmt stmt);

    public abstract Local Local(Position position, String s);

    public abstract LocalClassDecl LocalClassDecl(Position position, ClassDecl classdecl);

    public abstract LocalDecl LocalDecl(Position position, Flags flags, TypeNode typenode, String s);

    public abstract LocalDecl LocalDecl(Position position, Flags flags, TypeNode typenode, String s, Expr expr);

    public abstract MethodDecl MethodDecl(Position position, Flags flags, TypeNode typenode, String s, List list, List list1, Block block);

    public abstract New New(Position position, TypeNode typenode, List list);

    public abstract New New(Position position, TypeNode typenode, List list, ClassBody classbody);

    public abstract New New(Position position, Expr expr, TypeNode typenode, List list);

    public abstract New New(Position position, Expr expr, TypeNode typenode, List list, ClassBody classbody);

    public abstract NewArray NewArray(Position position, TypeNode typenode, List list);

    public abstract NewArray NewArray(Position position, TypeNode typenode, List list, int i);

    public abstract NewArray NewArray(Position position, TypeNode typenode, int i, ArrayInit arrayinit);

    public abstract NewArray NewArray(Position position, TypeNode typenode, List list, int i, ArrayInit arrayinit);

    public abstract NullLit NullLit(Position position);

    public abstract Return Return(Position position);

    public abstract Return Return(Position position, Expr expr);

    public abstract SourceCollection SourceCollection(Position position, List list);

    public abstract SourceFile SourceFile(Position position, List list);

    public abstract SourceFile SourceFile(Position position, List list, List list1);

    public abstract SourceFile SourceFile(Position position, PackageNode packagenode, List list, List list1);

    public abstract Special This(Position position);

    public abstract Special This(Position position, TypeNode typenode);

    public abstract Special Super(Position position);

    public abstract Special Super(Position position, TypeNode typenode);

    public abstract Special Special(Position position, Special.Kind kind);

    public abstract Special Special(Position position, Special.Kind kind, TypeNode typenode);

    public abstract StringLit StringLit(Position position, String s);

    public abstract Switch Switch(Position position, Expr expr, List list);

    public abstract Synchronized Synchronized(Position position, Expr expr, Block block);

    public abstract Throw Throw(Position position, Expr expr);

    public abstract Try Try(Position position, Block block, List list);

    public abstract Try Try(Position position, Block block, List list, Block block1);

    public abstract PackageNode PackageNode(Position position, Package package1);

    public abstract Unary Unary(Position position, Unary.Operator operator, Expr expr);

    public abstract Unary Unary(Position position, Expr expr, Unary.Operator operator);

    public abstract While While(Position position, Expr expr, Stmt stmt);
}
