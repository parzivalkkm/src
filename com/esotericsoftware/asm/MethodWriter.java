// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.esotericsoftware.asm;


// Referenced classes of package com.esotericsoftware.asm:
//            MethodVisitor, ByteVector, ClassWriter, Type, 
//            Label, AnnotationWriter, Attribute, Frame, 
//            Item, Handler, TypePath, Edge, 
//            ClassReader, AnnotationVisitor, Handle

class MethodWriter extends MethodVisitor
{

    MethodWriter(ClassWriter classwriter, int i1, String s1, String s2, String s3, String as[], boolean flag, 
            boolean flag1)
    {
        super(0x50000);
        r = new ByteVector();
        if(classwriter.D == null)
            classwriter.D = this;
        else
            classwriter.E.mv = this;
        classwriter.E = this;
        b = classwriter;
        c = i1;
        if("<init>".equals(s1))
            c |= 0x80000;
        d = classwriter.newUTF8(s1);
        e = classwriter.newUTF8(s2);
        f = s2;
        g = s3;
        if(as != null && as.length > 0)
        {
            j = as.length;
            k = new int[j];
            for(int j1 = 0; j1 < j; j1++)
                k[j1] = classwriter.newClass(as[j1]);

        }
        M = flag1 ? 0 : flag ? 1 : 2;
        if(flag || flag1)
        {
            int k1 = Type.getArgumentsAndReturnSizes(f) >> 2;
            if((i1 & 8) != 0)
                k1--;
            t = k1;
            T = k1;
            N = new Label();
            N.a |= 8;
            visitLabel(N);
        }
    }

    public void visitParameter(String s1, int i1)
    {
        if($ == null)
            $ = new ByteVector();
        Z++;
        $.putShort(s1 != null ? b.newUTF8(s1) : 0).putShort(i1);
    }

    public AnnotationVisitor visitAnnotationDefault()
    {
        l = new ByteVector();
        return new AnnotationWriter(b, false, l, null, 0);
    }

    public AnnotationVisitor visitAnnotation(String s1, boolean flag)
    {
        ByteVector bytevector = new ByteVector();
        bytevector.putShort(b.newUTF8(s1)).putShort(0);
        AnnotationWriter annotationwriter = new AnnotationWriter(b, true, bytevector, bytevector, 2);
        if(flag)
        {
            annotationwriter.g = m;
            m = annotationwriter;
        } else
        {
            annotationwriter.g = n;
            n = annotationwriter;
        }
        return annotationwriter;
    }

    public AnnotationVisitor visitTypeAnnotation(int i1, TypePath typepath, String s1, boolean flag)
    {
        ByteVector bytevector = new ByteVector();
        AnnotationWriter.a(i1, typepath, bytevector);
        bytevector.putShort(b.newUTF8(s1)).putShort(0);
        AnnotationWriter annotationwriter = new AnnotationWriter(b, true, bytevector, bytevector, bytevector.b - 2);
        if(flag)
        {
            annotationwriter.g = U;
            U = annotationwriter;
        } else
        {
            annotationwriter.g = V;
            V = annotationwriter;
        }
        return annotationwriter;
    }

    public AnnotationVisitor visitParameterAnnotation(int i1, String s1, boolean flag)
    {
        ByteVector bytevector = new ByteVector();
        if("Ljava/lang/Synthetic;".equals(s1))
        {
            S = Math.max(S, i1 + 1);
            return new AnnotationWriter(b, false, bytevector, null, 0);
        }
        bytevector.putShort(b.newUTF8(s1)).putShort(0);
        AnnotationWriter annotationwriter = new AnnotationWriter(b, true, bytevector, bytevector, 2);
        if(flag)
        {
            if(o == null)
                o = new AnnotationWriter[Type.getArgumentTypes(f).length];
            annotationwriter.g = o[i1];
            o[i1] = annotationwriter;
        } else
        {
            if(p == null)
                p = new AnnotationWriter[Type.getArgumentTypes(f).length];
            annotationwriter.g = p[i1];
            p[i1] = annotationwriter;
        }
        return annotationwriter;
    }

    public void visitAttribute(Attribute attribute)
    {
        if(attribute.isCodeAttribute())
        {
            attribute.a = J;
            J = attribute;
        } else
        {
            attribute.a = q;
            q = attribute;
        }
    }

    public void visitCode()
    {
    }

    public void visitFrame(int i1, int j1, Object aobj[], int k1, Object aobj1[])
    {
        if(M == 0)
            return;
        if(i1 == -1)
        {
            if(x == null)
                f();
            T = j1;
            int l1 = a(r.b, j1, k1);
            for(int j2 = 0; j2 < j1; j2++)
            {
                if(aobj[j2] instanceof String)
                {
                    z[l1++] = 0x1700000 | b.c((String)aobj[j2]);
                    continue;
                }
                if(aobj[j2] instanceof Integer)
                    z[l1++] = ((Integer)aobj[j2]).intValue();
                else
                    z[l1++] = 0x1800000 | b.a("", ((Label)aobj[j2]).c);
            }

            for(int k2 = 0; k2 < k1; k2++)
            {
                if(aobj1[k2] instanceof String)
                {
                    z[l1++] = 0x1700000 | b.c((String)aobj1[k2]);
                    continue;
                }
                if(aobj1[k2] instanceof Integer)
                    z[l1++] = ((Integer)aobj1[k2]).intValue();
                else
                    z[l1++] = 0x1800000 | b.a("", ((Label)aobj1[k2]).c);
            }

            b();
        } else
        {
            int i2;
            if(v == null)
            {
                v = new ByteVector();
                i2 = r.b;
            } else
            {
                i2 = r.b - w - 1;
                if(i2 < 0)
                    if(i1 == 3)
                        return;
                    else
                        throw new IllegalStateException();
            }
            switch(i1)
            {
            default:
                break;

            case 0: // '\0'
                T = j1;
                v.putByte(255).putShort(i2).putShort(j1);
                for(int l2 = 0; l2 < j1; l2++)
                    a(aobj[l2]);

                v.putShort(k1);
                for(int i3 = 0; i3 < k1; i3++)
                    a(aobj1[i3]);

                break;

            case 1: // '\001'
                T += j1;
                v.putByte(251 + j1).putShort(i2);
                for(int j3 = 0; j3 < j1; j3++)
                    a(aobj[j3]);

                break;

            case 2: // '\002'
                T -= j1;
                v.putByte(251 - j1).putShort(i2);
                break;

            case 3: // '\003'
                if(i2 < 64)
                    v.putByte(i2);
                else
                    v.putByte(251).putShort(i2);
                break;

            case 4: // '\004'
                if(i2 < 64)
                    v.putByte(64 + i2);
                else
                    v.putByte(247).putShort(i2);
                a(aobj1[0]);
                break;
            }
            w = r.b;
            u++;
        }
        s = Math.max(s, k1);
        t = Math.max(t, T);
    }

    public void visitInsn(int i1)
    {
        Y = r.b;
        r.putByte(i1);
        if(P != null)
        {
            if(M == 0)
            {
                P.h.a(i1, 0, null, null);
            } else
            {
                int j1 = Q + Frame.a[i1];
                if(j1 > R)
                    R = j1;
                Q = j1;
            }
            if(i1 >= 172 && i1 <= 177 || i1 == 191)
                e();
        }
    }

    public void visitIntInsn(int i1, int j1)
    {
        Y = r.b;
        if(P != null)
            if(M == 0)
                P.h.a(i1, j1, null, null);
            else
            if(i1 != 188)
            {
                int k1 = Q + 1;
                if(k1 > R)
                    R = k1;
                Q = k1;
            }
        if(i1 == 17)
            r.b(i1, j1);
        else
            r.a(i1, j1);
    }

    public void visitVarInsn(int i1, int j1)
    {
        Y = r.b;
        if(P != null)
            if(M == 0)
                P.h.a(i1, j1, null, null);
            else
            if(i1 == 169)
            {
                P.a |= 0x100;
                P.f = Q;
                e();
            } else
            {
                int k1 = Q + Frame.a[i1];
                if(k1 > R)
                    R = k1;
                Q = k1;
            }
        if(M != 2)
        {
            int l1;
            if(i1 == 22 || i1 == 24 || i1 == 55 || i1 == 57)
                l1 = j1 + 2;
            else
                l1 = j1 + 1;
            if(l1 > t)
                t = l1;
        }
        if(j1 < 4 && i1 != 169)
        {
            int i2;
            if(i1 < 54)
                i2 = 26 + (i1 - 21 << 2) + j1;
            else
                i2 = 59 + (i1 - 54 << 2) + j1;
            r.putByte(i2);
        } else
        if(j1 >= 256)
            r.putByte(196).b(i1, j1);
        else
            r.a(i1, j1);
        if(i1 >= 54 && M == 0 && A > 0)
            visitLabel(new Label());
    }

    public void visitTypeInsn(int i1, String s1)
    {
        Y = r.b;
        Item item = b.a(s1);
        if(P != null)
            if(M == 0)
                P.h.a(i1, r.b, b, item);
            else
            if(i1 == 187)
            {
                int j1 = Q + 1;
                if(j1 > R)
                    R = j1;
                Q = j1;
            }
        r.b(i1, item.a);
    }

    public void visitFieldInsn(int i1, String s1, String s2, String s3)
    {
        Y = r.b;
        Item item = b.a(s1, s2, s3);
        if(P != null)
            if(M == 0)
            {
                P.h.a(i1, 0, b, item);
            } else
            {
                char c1 = s3.charAt(0);
                int j1;
                switch(i1)
                {
                case 178: 
                    j1 = Q + (c1 != 'D' && c1 != 'J' ? 1 : 2);
                    break;

                case 179: 
                    j1 = Q + (c1 != 'D' && c1 != 'J' ? -1 : -2);
                    break;

                case 180: 
                    j1 = Q + (c1 != 'D' && c1 != 'J' ? 0 : 1);
                    break;

                default:
                    j1 = Q + (c1 != 'D' && c1 != 'J' ? -2 : -3);
                    break;
                }
                if(j1 > R)
                    R = j1;
                Q = j1;
            }
        r.b(i1, item.a);
    }

    public void visitMethodInsn(int i1, String s1, String s2, String s3, boolean flag)
    {
        Y = r.b;
        Item item = b.a(s1, s2, s3, flag);
        int j1 = item.c;
        if(P != null)
            if(M == 0)
            {
                P.h.a(i1, 0, b, item);
            } else
            {
                if(j1 == 0)
                {
                    j1 = Type.getArgumentsAndReturnSizes(s3);
                    item.c = j1;
                }
                int k1;
                if(i1 == 184)
                    k1 = (Q - (j1 >> 2)) + (j1 & 3) + 1;
                else
                    k1 = (Q - (j1 >> 2)) + (j1 & 3);
                if(k1 > R)
                    R = k1;
                Q = k1;
            }
        if(i1 == 185)
        {
            if(j1 == 0)
            {
                j1 = Type.getArgumentsAndReturnSizes(s3);
                item.c = j1;
            }
            r.b(185, item.a).a(j1 >> 2, 0);
        } else
        {
            r.b(i1, item.a);
        }
    }

    public transient void visitInvokeDynamicInsn(String s1, String s2, Handle handle, Object aobj[])
    {
        Y = r.b;
        Item item = b.a(s1, s2, handle, aobj);
        int i1 = item.c;
        if(P != null)
            if(M == 0)
            {
                P.h.a(186, 0, b, item);
            } else
            {
                if(i1 == 0)
                {
                    i1 = Type.getArgumentsAndReturnSizes(s2);
                    item.c = i1;
                }
                int j1 = (Q - (i1 >> 2)) + (i1 & 3) + 1;
                if(j1 > R)
                    R = j1;
                Q = j1;
            }
        r.b(186, item.a);
        r.putShort(0);
    }

    public void visitJumpInsn(int i1, Label label)
    {
        Y = r.b;
        Label label1 = null;
        if(P != null)
            if(M == 0)
            {
                P.h.a(i1, 0, null, null);
                label.a().a |= 0x10;
                a(0, label);
                if(i1 != 167)
                    label1 = new Label();
            } else
            if(i1 == 168)
            {
                if((label.a & 0x200) == 0)
                {
                    label.a |= 0x200;
                    L++;
                }
                P.a |= 0x80;
                a(Q + 1, label);
                label1 = new Label();
            } else
            {
                Q += Frame.a[i1];
                a(Q, label);
            }
        if((label.a & 2) != 0 && label.c - r.b < -32768)
        {
            if(i1 == 167)
                r.putByte(200);
            else
            if(i1 == 168)
            {
                r.putByte(201);
            } else
            {
                if(label1 != null)
                    label1.a |= 0x10;
                r.putByte(i1 > 166 ? i1 ^ 1 : (i1 + 1 ^ 1) - 1);
                r.putShort(8);
                r.putByte(200);
            }
            label.a(this, r, r.b - 1, true);
        } else
        {
            r.putByte(i1);
            label.a(this, r, r.b - 1, false);
        }
        if(P != null)
        {
            if(label1 != null)
                visitLabel(label1);
            if(i1 == 167)
                e();
        }
    }

    public void visitLabel(Label label)
    {
        K |= label.a(this, r.b, r.a);
        if((label.a & 1) != 0)
            return;
        if(M == 0)
        {
            if(P != null)
            {
                if(label.c == P.c)
                {
                    P.a |= label.a & 0x10;
                    label.h = P.h;
                    return;
                }
                a(0, label);
            }
            P = label;
            if(label.h == null)
            {
                label.h = new Frame();
                label.h.b = label;
            }
            if(O != null)
            {
                if(label.c == O.c)
                {
                    O.a |= label.a & 0x10;
                    label.h = O.h;
                    P = O;
                    return;
                }
                O.i = label;
            }
            O = label;
        } else
        if(M == 1)
        {
            if(P != null)
            {
                P.g = R;
                a(Q, label);
            }
            P = label;
            Q = 0;
            R = 0;
            if(O != null)
                O.i = label;
            O = label;
        }
    }

    public void visitLdcInsn(Object obj)
    {
        Y = r.b;
        Item item = b.a(obj);
        if(P != null)
            if(M == 0)
            {
                P.h.a(18, 0, b, item);
            } else
            {
                int i1;
                if(item.b == 5 || item.b == 6)
                    i1 = Q + 2;
                else
                    i1 = Q + 1;
                if(i1 > R)
                    R = i1;
                Q = i1;
            }
        int j1 = item.a;
        if(item.b == 5 || item.b == 6)
            r.b(20, j1);
        else
        if(j1 >= 256)
            r.b(19, j1);
        else
            r.a(18, j1);
    }

    public void visitIincInsn(int i1, int j1)
    {
        Y = r.b;
        if(P != null && M == 0)
            P.h.a(132, i1, null, null);
        if(M != 2)
        {
            int k1 = i1 + 1;
            if(k1 > t)
                t = k1;
        }
        if(i1 > 255 || j1 > 127 || j1 < -128)
            r.putByte(196).b(132, i1).putShort(j1);
        else
            r.putByte(132).a(i1, j1);
    }

    public transient void visitTableSwitchInsn(int i1, int j1, Label label, Label alabel[])
    {
        Y = r.b;
        int k1 = r.b;
        r.putByte(170);
        r.putByteArray(null, 0, (4 - r.b % 4) % 4);
        label.a(this, r, k1, true);
        r.putInt(i1).putInt(j1);
        for(int l1 = 0; l1 < alabel.length; l1++)
            alabel[l1].a(this, r, k1, true);

        a(label, alabel);
    }

    public void visitLookupSwitchInsn(Label label, int ai[], Label alabel[])
    {
        Y = r.b;
        int i1 = r.b;
        r.putByte(171);
        r.putByteArray(null, 0, (4 - r.b % 4) % 4);
        label.a(this, r, i1, true);
        r.putInt(alabel.length);
        for(int j1 = 0; j1 < alabel.length; j1++)
        {
            r.putInt(ai[j1]);
            alabel[j1].a(this, r, i1, true);
        }

        a(label, alabel);
    }

    private void a(Label label, Label alabel[])
    {
        if(P != null)
        {
            if(M == 0)
            {
                P.h.a(171, 0, null, null);
                a(0, label);
                label.a().a |= 0x10;
                for(int i1 = 0; i1 < alabel.length; i1++)
                {
                    a(0, alabel[i1]);
                    alabel[i1].a().a |= 0x10;
                }

            } else
            {
                Q--;
                a(Q, label);
                for(int j1 = 0; j1 < alabel.length; j1++)
                    a(Q, alabel[j1]);

            }
            e();
        }
    }

    public void visitMultiANewArrayInsn(String s1, int i1)
    {
        Y = r.b;
        Item item = b.a(s1);
        if(P != null)
            if(M == 0)
                P.h.a(197, i1, b, item);
            else
                Q += 1 - i1;
        r.b(197, item.a).putByte(i1);
    }

    public AnnotationVisitor visitInsnAnnotation(int i1, TypePath typepath, String s1, boolean flag)
    {
        ByteVector bytevector = new ByteVector();
        i1 = i1 & 0xff0000ff | Y << 8;
        AnnotationWriter.a(i1, typepath, bytevector);
        bytevector.putShort(b.newUTF8(s1)).putShort(0);
        AnnotationWriter annotationwriter = new AnnotationWriter(b, true, bytevector, bytevector, bytevector.b - 2);
        if(flag)
        {
            annotationwriter.g = W;
            W = annotationwriter;
        } else
        {
            annotationwriter.g = X;
            X = annotationwriter;
        }
        return annotationwriter;
    }

    public void visitTryCatchBlock(Label label, Label label1, Label label2, String s1)
    {
        A++;
        Handler handler = new Handler();
        handler.a = label;
        handler.b = label1;
        handler.c = label2;
        handler.d = s1;
        handler.e = s1 == null ? 0 : b.newClass(s1);
        if(C == null)
            B = handler;
        else
            C.f = handler;
        C = handler;
    }

    public AnnotationVisitor visitTryCatchAnnotation(int i1, TypePath typepath, String s1, boolean flag)
    {
        ByteVector bytevector = new ByteVector();
        AnnotationWriter.a(i1, typepath, bytevector);
        bytevector.putShort(b.newUTF8(s1)).putShort(0);
        AnnotationWriter annotationwriter = new AnnotationWriter(b, true, bytevector, bytevector, bytevector.b - 2);
        if(flag)
        {
            annotationwriter.g = W;
            W = annotationwriter;
        } else
        {
            annotationwriter.g = X;
            X = annotationwriter;
        }
        return annotationwriter;
    }

    public void visitLocalVariable(String s1, String s2, String s3, Label label, Label label1, int i1)
    {
        if(s3 != null)
        {
            if(G == null)
                G = new ByteVector();
            F++;
            G.putShort(label.c).putShort(label1.c - label.c).putShort(b.newUTF8(s1)).putShort(b.newUTF8(s3)).putShort(i1);
        }
        if(E == null)
            E = new ByteVector();
        D++;
        E.putShort(label.c).putShort(label1.c - label.c).putShort(b.newUTF8(s1)).putShort(b.newUTF8(s2)).putShort(i1);
        if(M != 2)
        {
            char c1 = s2.charAt(0);
            int j1 = i1 + (c1 != 'J' && c1 != 'D' ? 1 : 2);
            if(j1 > t)
                t = j1;
        }
    }

    public AnnotationVisitor visitLocalVariableAnnotation(int i1, TypePath typepath, Label alabel[], Label alabel1[], int ai[], String s1, boolean flag)
    {
        ByteVector bytevector = new ByteVector();
        bytevector.putByte(i1 >>> 24).putShort(alabel.length);
        for(int j1 = 0; j1 < alabel.length; j1++)
            bytevector.putShort(alabel[j1].c).putShort(alabel1[j1].c - alabel[j1].c).putShort(ai[j1]);

        if(typepath == null)
        {
            bytevector.putByte(0);
        } else
        {
            int k1 = typepath.a[typepath.b] * 2 + 1;
            bytevector.putByteArray(typepath.a, typepath.b, k1);
        }
        bytevector.putShort(b.newUTF8(s1)).putShort(0);
        AnnotationWriter annotationwriter = new AnnotationWriter(b, true, bytevector, bytevector, bytevector.b - 2);
        if(flag)
        {
            annotationwriter.g = W;
            W = annotationwriter;
        } else
        {
            annotationwriter.g = X;
            X = annotationwriter;
        }
        return annotationwriter;
    }

    public void visitLineNumber(int i1, Label label)
    {
        if(I == null)
            I = new ByteVector();
        H++;
        I.putShort(label.c);
        I.putShort(i1);
    }

    public void visitMaxs(int i1, int j1)
    {
        if(K)
            d();
        if(M == 0)
        {
            for(Handler handler = B; handler != null; handler = handler.f)
            {
                Label label = handler.a.a();
                Label label2 = handler.c.a();
                Label label7 = handler.b.a();
                String s1 = handler.d != null ? handler.d : "java/lang/Throwable";
                int k2 = 0x1700000 | b.c(s1);
                label2.a |= 0x10;
                for(; label != label7; label = label.i)
                {
                    Edge edge1 = new Edge();
                    edge1.a = k2;
                    edge1.b = label2;
                    edge1.c = label.j;
                    label.j = edge1;
                }

            }

            Frame frame = N.h;
            Type atype[] = Type.getArgumentTypes(f);
            frame.a(b, c, atype, t);
            b(frame);
            int i2 = 0;
            for(Label label13 = N; label13 != null;)
            {
                Label label15 = label13;
                label13 = label13.k;
                label15.k = null;
                Frame frame1 = label15.h;
                if((label15.a & 0x10) != 0)
                    label15.a |= 0x20;
                label15.a |= 0x40;
                int i3 = frame1.d.length + label15.g;
                if(i3 > i2)
                    i2 = i3;
                Edge edge3 = label15.j;
                while(edge3 != null) 
                {
                    Label label18 = edge3.b.a();
                    boolean flag = frame1.a(b, label18.h, edge3.a);
                    if(flag && label18.k == null)
                    {
                        label18.k = label13;
                        label13 = label18;
                    }
                    edge3 = edge3.c;
                }
            }

            for(Label label16 = N; label16 != null; label16 = label16.i)
            {
                Frame frame2 = label16.h;
                if((label16.a & 0x20) != 0)
                    b(frame2);
                if((label16.a & 0x40) != 0)
                    continue;
                Label label17 = label16.i;
                int j3 = label16.c;
                int k3 = (label17 != null ? label17.c : r.b) - 1;
                if(k3 < j3)
                    continue;
                i2 = Math.max(i2, 1);
                for(int l3 = j3; l3 < k3; l3++)
                    r.a[l3] = 0;

                r.a[k3] = -65;
                int i4 = a(j3, 0, 1);
                z[i4] = 0x1700000 | b.c("java/lang/Throwable");
                b();
                B = Handler.a(B, label16, label17);
            }

            Handler handler1 = B;
            A = 0;
            for(; handler1 != null; handler1 = handler1.f)
                A++;

            s = i2;
        } else
        if(M == 1)
        {
            for(Handler handler2 = B; handler2 != null; handler2 = handler2.f)
            {
                Label label1 = handler2.a;
                Label label3 = handler2.c;
                for(Label label8 = handler2.b; label1 != label8; label1 = label1.i)
                {
                    Edge edge = new Edge();
                    edge.a = 0x7fffffff;
                    edge.b = label3;
                    if((label1.a & 0x80) == 0)
                    {
                        edge.c = label1.j;
                        label1.j = edge;
                    } else
                    {
                        edge.c = label1.j.c.c;
                        label1.j.c.c = edge;
                    }
                }

            }

            if(L > 0)
            {
                int k1 = 0;
                N.b(null, 1L, L);
                for(Label label4 = N; label4 != null; label4 = label4.i)
                {
                    if((label4.a & 0x80) == 0)
                        continue;
                    Label label9 = label4.j.c.b;
                    if((label9.a & 0x400) == 0)
                    {
                        k1++;
                        label9.b(null, (long)k1 / 32L << 32 | 1L << k1 % 32, L);
                    }
                }

                for(Label label5 = N; label5 != null; label5 = label5.i)
                {
                    if((label5.a & 0x80) == 0)
                        continue;
                    for(Label label10 = N; label10 != null; label10 = label10.i)
                        label10.a &= 0xfffff7ff;

                    Label label14 = label5.j.c.b;
                    label14.b(label5, 0L, L);
                }

            }
            int l1 = 0;
            for(Label label6 = N; label6 != null;)
            {
                Label label11 = label6;
                label6 = label6.k;
                int j2 = label11.f;
                int l2 = j2 + label11.g;
                if(l2 > l1)
                    l1 = l2;
                Edge edge2 = label11.j;
                if((label11.a & 0x80) != 0)
                    edge2 = edge2.c;
                while(edge2 != null) 
                {
                    Label label12 = edge2.b;
                    if((label12.a & 8) == 0)
                    {
                        label12.f = edge2.a != 0x7fffffff ? j2 + edge2.a : 1;
                        label12.a |= 8;
                        label12.k = label6;
                        label6 = label12;
                    }
                    edge2 = edge2.c;
                }
            }

            s = Math.max(i1, l1);
        } else
        {
            s = i1;
            t = j1;
        }
    }

    public void visitEnd()
    {
    }

    private void a(int i1, Label label)
    {
        Edge edge = new Edge();
        edge.a = i1;
        edge.b = label;
        edge.c = P.j;
        P.j = edge;
    }

    private void e()
    {
        if(M == 0)
        {
            Label label = new Label();
            label.h = new Frame();
            label.h.b = label;
            label.a(this, r.b, r.a);
            O.i = label;
            O = label;
        } else
        {
            P.g = R;
        }
        P = null;
    }

    private void b(Frame frame)
    {
        int i1 = 0;
        int j1 = 0;
        int k1 = 0;
        int ai[] = frame.c;
        int ai1[] = frame.d;
        for(int l1 = 0; l1 < ai.length; l1++)
        {
            int l2 = ai[l1];
            if(l2 == 0x1000000)
            {
                i1++;
            } else
            {
                j1 += i1 + 1;
                i1 = 0;
            }
            if(l2 == 0x1000004 || l2 == 0x1000003)
                l1++;
        }

        for(int i2 = 0; i2 < ai1.length; i2++)
        {
            int i3 = ai1[i2];
            k1++;
            if(i3 == 0x1000004 || i3 == 0x1000003)
                i2++;
        }

        int l3 = a(frame.b.c, j1, k1);
        int j2 = 0;
        for(; j1 > 0; j1--)
        {
            int j3 = ai[j2];
            z[l3++] = j3;
            if(j3 == 0x1000004 || j3 == 0x1000003)
                j2++;
            j2++;
        }

        for(int k2 = 0; k2 < ai1.length; k2++)
        {
            int k3 = ai1[k2];
            z[l3++] = k3;
            if(k3 == 0x1000004 || k3 == 0x1000003)
                k2++;
        }

        b();
    }

    private void f()
    {
        int i1 = a(0, f.length() + 1, 0);
        if((c & 8) == 0)
            if((c & 0x80000) == 0)
                z[i1++] = 0x1700000 | b.c(b.I);
            else
                z[i1++] = 6;
        int j1 = 1;
        do
        {
            int k1 = j1;
            switch(f.charAt(j1++))
            {
            case 66: // 'B'
            case 67: // 'C'
            case 73: // 'I'
            case 83: // 'S'
            case 90: // 'Z'
                z[i1++] = 1;
                break;

            case 70: // 'F'
                z[i1++] = 2;
                break;

            case 74: // 'J'
                z[i1++] = 4;
                break;

            case 68: // 'D'
                z[i1++] = 3;
                break;

            case 91: // '['
                for(; f.charAt(j1) == '['; j1++);
                if(f.charAt(j1) == 'L')
                    for(j1++; f.charAt(j1) != ';'; j1++);
                z[i1++] = 0x1700000 | b.c(f.substring(k1, ++j1));
                break;

            case 76: // 'L'
                for(; f.charAt(j1) != ';'; j1++);
                z[i1++] = 0x1700000 | b.c(f.substring(k1 + 1, j1++));
                break;

            case 69: // 'E'
            case 71: // 'G'
            case 72: // 'H'
            case 75: // 'K'
            case 77: // 'M'
            case 78: // 'N'
            case 79: // 'O'
            case 80: // 'P'
            case 81: // 'Q'
            case 82: // 'R'
            case 84: // 'T'
            case 85: // 'U'
            case 86: // 'V'
            case 87: // 'W'
            case 88: // 'X'
            case 89: // 'Y'
            default:
                z[1] = i1 - 3;
                b();
                return;
            }
        } while(true);
    }

    private int a(int i1, int j1, int k1)
    {
        int l1 = 3 + j1 + k1;
        if(z == null || z.length < l1)
            z = new int[l1];
        z[0] = i1;
        z[1] = j1;
        z[2] = k1;
        return 3;
    }

    private void b()
    {
        if(x != null)
        {
            if(v == null)
                v = new ByteVector();
            c();
            u++;
        }
        x = z;
        z = null;
    }

    private void c()
    {
        int i1 = z[1];
        int j1 = z[2];
        if((b.b & 0xffff) < 50)
        {
            v.putShort(z[0]).putShort(i1);
            a(3, 3 + i1);
            v.putShort(j1);
            a(3 + i1, 3 + i1 + j1);
            return;
        }
        int k1 = x[1];
        char c1 = '\377';
        int l1 = 0;
        int i2;
        if(u == 0)
            i2 = z[0];
        else
            i2 = z[0] - x[0] - 1;
        if(j1 == 0)
        {
            l1 = i1 - k1;
            switch(l1)
            {
            case -3: 
            case -2: 
            case -1: 
                c1 = '\370';
                k1 = i1;
                break;

            case 0: // '\0'
                c1 = i2 >= 64 ? '\373' : '\0';
                break;

            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
                c1 = '\374';
                break;
            }
        } else
        if(i1 == k1 && j1 == 1)
            c1 = i2 >= 63 ? '\367' : '@';
        if(c1 != '\377')
        {
            int j2 = 3;
            int k2 = 0;
            do
            {
                if(k2 >= k1)
                    break;
                if(z[j2] != x[j2])
                {
                    c1 = '\377';
                    break;
                }
                j2++;
                k2++;
            } while(true);
        }
        switch(c1)
        {
        case 0: // '\0'
            v.putByte(i2);
            break;

        case 64: // '@'
            v.putByte(64 + i2);
            a(3 + i1, 4 + i1);
            break;

        case 247: 
            v.putByte(247).putShort(i2);
            a(3 + i1, 4 + i1);
            break;

        case 251: 
            v.putByte(251).putShort(i2);
            break;

        case 248: 
            v.putByte(251 + l1).putShort(i2);
            break;

        case 252: 
            v.putByte(251 + l1).putShort(i2);
            a(3 + k1, 3 + i1);
            break;

        default:
            v.putByte(255).putShort(i2).putShort(i1);
            a(3, 3 + i1);
            v.putShort(j1);
            a(3 + i1, 3 + i1 + j1);
            break;
        }
    }

    private void a(int i1, int j1)
    {
        for(int k1 = i1; k1 < j1; k1++)
        {
            int l1 = z[k1];
            int i2 = l1 & 0xf0000000;
            if(i2 == 0)
            {
                int j2 = l1 & 0xfffff;
                switch(l1 & 0xff00000)
                {
                case 24117248: 
                    v.putByte(7).putShort(b.newClass(b.H[j2].g));
                    break;

                case 25165824: 
                    v.putByte(8).putShort(b.H[j2].c);
                    break;

                default:
                    v.putByte(j2);
                    break;
                }
                continue;
            }
            StringBuffer stringbuffer = new StringBuffer();
            for(i2 >>= 28; i2-- > 0;)
                stringbuffer.append('[');

            if((l1 & 0xff00000) == 0x1700000)
            {
                stringbuffer.append('L');
                stringbuffer.append(b.H[l1 & 0xfffff].g);
                stringbuffer.append(';');
            } else
            {
                switch(l1 & 0xf)
                {
                case 1: // '\001'
                    stringbuffer.append('I');
                    break;

                case 2: // '\002'
                    stringbuffer.append('F');
                    break;

                case 3: // '\003'
                    stringbuffer.append('D');
                    break;

                case 9: // '\t'
                    stringbuffer.append('Z');
                    break;

                case 10: // '\n'
                    stringbuffer.append('B');
                    break;

                case 11: // '\013'
                    stringbuffer.append('C');
                    break;

                case 12: // '\f'
                    stringbuffer.append('S');
                    break;

                case 4: // '\004'
                case 5: // '\005'
                case 6: // '\006'
                case 7: // '\007'
                case 8: // '\b'
                default:
                    stringbuffer.append('J');
                    break;
                }
            }
            v.putByte(7).putShort(b.newClass(stringbuffer.toString()));
        }

    }

    private void a(Object obj)
    {
        if(obj instanceof String)
            v.putByte(7).putShort(b.newClass((String)obj));
        else
        if(obj instanceof Integer)
            v.putByte(((Integer)obj).intValue());
        else
            v.putByte(8).putShort(((Label)obj).c);
    }

    final int a()
    {
        if(h != 0)
            return 6 + i;
        int i1 = 8;
        if(r.b > 0)
        {
            if(r.b > 65535)
                throw new RuntimeException("Method code too large!");
            b.newUTF8("Code");
            i1 += 18 + r.b + 8 * A;
            if(E != null)
            {
                b.newUTF8("LocalVariableTable");
                i1 += 8 + E.b;
            }
            if(G != null)
            {
                b.newUTF8("LocalVariableTypeTable");
                i1 += 8 + G.b;
            }
            if(I != null)
            {
                b.newUTF8("LineNumberTable");
                i1 += 8 + I.b;
            }
            if(v != null)
            {
                boolean flag = (b.b & 0xffff) >= 50;
                b.newUTF8(flag ? "StackMapTable" : "StackMap");
                i1 += 8 + v.b;
            }
            if(W != null)
            {
                b.newUTF8("RuntimeVisibleTypeAnnotations");
                i1 += 8 + W.a();
            }
            if(X != null)
            {
                b.newUTF8("RuntimeInvisibleTypeAnnotations");
                i1 += 8 + X.a();
            }
            if(J != null)
                i1 += J.a(b, r.a, r.b, s, t);
        }
        if(j > 0)
        {
            b.newUTF8("Exceptions");
            i1 += 8 + 2 * j;
        }
        if((c & 0x1000) != 0 && ((b.b & 0xffff) < 49 || (c & 0x40000) != 0))
        {
            b.newUTF8("Synthetic");
            i1 += 6;
        }
        if((c & 0x20000) != 0)
        {
            b.newUTF8("Deprecated");
            i1 += 6;
        }
        if(g != null)
        {
            b.newUTF8("Signature");
            b.newUTF8(g);
            i1 += 8;
        }
        if($ != null)
        {
            b.newUTF8("MethodParameters");
            i1 += 7 + $.b;
        }
        if(l != null)
        {
            b.newUTF8("AnnotationDefault");
            i1 += 6 + l.b;
        }
        if(m != null)
        {
            b.newUTF8("RuntimeVisibleAnnotations");
            i1 += 8 + m.a();
        }
        if(n != null)
        {
            b.newUTF8("RuntimeInvisibleAnnotations");
            i1 += 8 + n.a();
        }
        if(U != null)
        {
            b.newUTF8("RuntimeVisibleTypeAnnotations");
            i1 += 8 + U.a();
        }
        if(V != null)
        {
            b.newUTF8("RuntimeInvisibleTypeAnnotations");
            i1 += 8 + V.a();
        }
        if(o != null)
        {
            b.newUTF8("RuntimeVisibleParameterAnnotations");
            i1 += 7 + 2 * (o.length - S);
            for(int j1 = o.length - 1; j1 >= S; j1--)
                i1 += o[j1] != null ? o[j1].a() : 0;

        }
        if(p != null)
        {
            b.newUTF8("RuntimeInvisibleParameterAnnotations");
            i1 += 7 + 2 * (p.length - S);
            for(int k1 = p.length - 1; k1 >= S; k1--)
                i1 += p[k1] != null ? p[k1].a() : 0;

        }
        if(q != null)
            i1 += q.a(b, null, 0, -1, -1);
        return i1;
    }

    final void a(ByteVector bytevector)
    {
        byte byte0 = 64;
        int i1 = 0xe0000 | (c & 0x40000) / 64;
        bytevector.putShort(c & ~i1).putShort(d).putShort(e);
        if(h != 0)
        {
            bytevector.putByteArray(b.M.b, h, i);
            return;
        }
        int j1 = 0;
        if(r.b > 0)
            j1++;
        if(j > 0)
            j1++;
        if((c & 0x1000) != 0 && ((b.b & 0xffff) < 49 || (c & 0x40000) != 0))
            j1++;
        if((c & 0x20000) != 0)
            j1++;
        if(g != null)
            j1++;
        if($ != null)
            j1++;
        if(l != null)
            j1++;
        if(m != null)
            j1++;
        if(n != null)
            j1++;
        if(U != null)
            j1++;
        if(V != null)
            j1++;
        if(o != null)
            j1++;
        if(p != null)
            j1++;
        if(q != null)
            j1 += q.a();
        bytevector.putShort(j1);
        if(r.b > 0)
        {
            int l1 = 12 + r.b + 8 * A;
            if(E != null)
                l1 += 8 + E.b;
            if(G != null)
                l1 += 8 + G.b;
            if(I != null)
                l1 += 8 + I.b;
            if(v != null)
                l1 += 8 + v.b;
            if(W != null)
                l1 += 8 + W.a();
            if(X != null)
                l1 += 8 + X.a();
            if(J != null)
                l1 += J.a(b, r.a, r.b, s, t);
            bytevector.putShort(b.newUTF8("Code")).putInt(l1);
            bytevector.putShort(s).putShort(t);
            bytevector.putInt(r.b).putByteArray(r.a, 0, r.b);
            bytevector.putShort(A);
            if(A > 0)
            {
                for(Handler handler = B; handler != null; handler = handler.f)
                    bytevector.putShort(handler.a.c).putShort(handler.b.c).putShort(handler.c.c).putShort(handler.e);

            }
            int k1 = 0;
            if(E != null)
                k1++;
            if(G != null)
                k1++;
            if(I != null)
                k1++;
            if(v != null)
                k1++;
            if(W != null)
                k1++;
            if(X != null)
                k1++;
            if(J != null)
                k1 += J.a();
            bytevector.putShort(k1);
            if(E != null)
            {
                bytevector.putShort(b.newUTF8("LocalVariableTable"));
                bytevector.putInt(E.b + 2).putShort(D);
                bytevector.putByteArray(E.a, 0, E.b);
            }
            if(G != null)
            {
                bytevector.putShort(b.newUTF8("LocalVariableTypeTable"));
                bytevector.putInt(G.b + 2).putShort(F);
                bytevector.putByteArray(G.a, 0, G.b);
            }
            if(I != null)
            {
                bytevector.putShort(b.newUTF8("LineNumberTable"));
                bytevector.putInt(I.b + 2).putShort(H);
                bytevector.putByteArray(I.a, 0, I.b);
            }
            if(v != null)
            {
                boolean flag = (b.b & 0xffff) >= 50;
                bytevector.putShort(b.newUTF8(flag ? "StackMapTable" : "StackMap"));
                bytevector.putInt(v.b + 2).putShort(u);
                bytevector.putByteArray(v.a, 0, v.b);
            }
            if(W != null)
            {
                bytevector.putShort(b.newUTF8("RuntimeVisibleTypeAnnotations"));
                W.a(bytevector);
            }
            if(X != null)
            {
                bytevector.putShort(b.newUTF8("RuntimeInvisibleTypeAnnotations"));
                X.a(bytevector);
            }
            if(J != null)
                J.a(b, r.a, r.b, t, s, bytevector);
        }
        if(j > 0)
        {
            bytevector.putShort(b.newUTF8("Exceptions")).putInt(2 * j + 2);
            bytevector.putShort(j);
            for(int i2 = 0; i2 < j; i2++)
                bytevector.putShort(k[i2]);

        }
        if((c & 0x1000) != 0 && ((b.b & 0xffff) < 49 || (c & 0x40000) != 0))
            bytevector.putShort(b.newUTF8("Synthetic")).putInt(0);
        if((c & 0x20000) != 0)
            bytevector.putShort(b.newUTF8("Deprecated")).putInt(0);
        if(g != null)
            bytevector.putShort(b.newUTF8("Signature")).putInt(2).putShort(b.newUTF8(g));
        if($ != null)
        {
            bytevector.putShort(b.newUTF8("MethodParameters"));
            bytevector.putInt($.b + 1).putByte(Z);
            bytevector.putByteArray($.a, 0, $.b);
        }
        if(l != null)
        {
            bytevector.putShort(b.newUTF8("AnnotationDefault"));
            bytevector.putInt(l.b);
            bytevector.putByteArray(l.a, 0, l.b);
        }
        if(m != null)
        {
            bytevector.putShort(b.newUTF8("RuntimeVisibleAnnotations"));
            m.a(bytevector);
        }
        if(n != null)
        {
            bytevector.putShort(b.newUTF8("RuntimeInvisibleAnnotations"));
            n.a(bytevector);
        }
        if(U != null)
        {
            bytevector.putShort(b.newUTF8("RuntimeVisibleTypeAnnotations"));
            U.a(bytevector);
        }
        if(V != null)
        {
            bytevector.putShort(b.newUTF8("RuntimeInvisibleTypeAnnotations"));
            V.a(bytevector);
        }
        if(o != null)
        {
            bytevector.putShort(b.newUTF8("RuntimeVisibleParameterAnnotations"));
            AnnotationWriter.a(o, S, bytevector);
        }
        if(p != null)
        {
            bytevector.putShort(b.newUTF8("RuntimeInvisibleParameterAnnotations"));
            AnnotationWriter.a(p, S, bytevector);
        }
        if(q != null)
            q.a(b, null, 0, -1, -1, bytevector);
    }

    private void d()
    {
        byte abyte0[] = r.a;
        int ai[] = new int[0];
        int ai1[] = new int[0];
        boolean aflag[] = new boolean[r.b];
        int i1 = 3;
        do
        {
            if(i1 == 3)
                i1 = 2;
            int j1 = 0;
            do
            {
                if(j1 >= abyte0.length)
                    break;
                int k2 = abyte0[j1] & 0xff;
                int i3 = 0;
                switch(ClassWriter.a[k2])
                {
                case 0: // '\0'
                case 4: // '\004'
                    j1++;
                    break;

                case 9: // '\t'
                    int l3;
                    if(k2 > 201)
                    {
                        k2 = k2 >= 218 ? k2 - 20 : k2 - 49;
                        l3 = j1 + c(abyte0, j1 + 1);
                    } else
                    {
                        l3 = j1 + b(abyte0, j1 + 1);
                    }
                    int l5 = a(ai, ai1, j1, l3);
                    if((l5 < -32768 || l5 > 32767) && !aflag[j1])
                    {
                        if(k2 == 167 || k2 == 168)
                            i3 = 2;
                        else
                            i3 = 5;
                        aflag[j1] = true;
                    }
                    j1 += 3;
                    break;

                case 10: // '\n'
                    j1 += 5;
                    break;

                case 14: // '\016'
                    if(i1 == 1)
                    {
                        int i6 = a(ai, ai1, 0, j1);
                        i3 = -(i6 & 3);
                    } else
                    if(!aflag[j1])
                    {
                        i3 = j1 & 3;
                        aflag[j1] = true;
                    }
                    j1 = (j1 + 4) - (j1 & 3);
                    j1 += 4 * ((a(abyte0, j1 + 8) - a(abyte0, j1 + 4)) + 1) + 12;
                    break;

                case 15: // '\017'
                    if(i1 == 1)
                    {
                        int j6 = a(ai, ai1, 0, j1);
                        i3 = -(j6 & 3);
                    } else
                    if(!aflag[j1])
                    {
                        i3 = j1 & 3;
                        aflag[j1] = true;
                    }
                    j1 = (j1 + 4) - (j1 & 3);
                    j1 += 8 * a(abyte0, j1 + 4) + 8;
                    break;

                case 17: // '\021'
                    int l2 = abyte0[j1 + 1] & 0xff;
                    if(l2 == 132)
                        j1 += 6;
                    else
                        j1 += 4;
                    break;

                case 1: // '\001'
                case 3: // '\003'
                case 11: // '\013'
                    j1 += 2;
                    break;

                case 2: // '\002'
                case 5: // '\005'
                case 6: // '\006'
                case 12: // '\f'
                case 13: // '\r'
                    j1 += 3;
                    break;

                case 7: // '\007'
                case 8: // '\b'
                    j1 += 5;
                    break;

                case 16: // '\020'
                default:
                    j1 += 4;
                    break;
                }
                if(i3 != 0)
                {
                    int ai2[] = new int[ai.length + 1];
                    int ai3[] = new int[ai1.length + 1];
                    System.arraycopy(ai, 0, ai2, 0, ai.length);
                    System.arraycopy(ai1, 0, ai3, 0, ai1.length);
                    ai2[ai.length] = j1;
                    ai3[ai1.length] = i3;
                    ai = ai2;
                    ai1 = ai3;
                    if(i3 > 0)
                        i1 = 3;
                }
            } while(true);
            if(i1 < 3)
                i1--;
        } while(i1 != 0);
        ByteVector bytevector = new ByteVector(r.b);
        int k1 = 0;
        do
        {
            if(k1 >= r.b)
                break;
            int j3 = abyte0[k1] & 0xff;
            switch(ClassWriter.a[j3])
            {
            case 0: // '\0'
            case 4: // '\004'
                bytevector.putByte(j3);
                k1++;
                break;

            case 9: // '\t'
                int i4;
                if(j3 > 201)
                {
                    j3 = j3 >= 218 ? j3 - 20 : j3 - 49;
                    i4 = k1 + c(abyte0, k1 + 1);
                } else
                {
                    i4 = k1 + b(abyte0, k1 + 1);
                }
                int k6 = a(ai, ai1, k1, i4);
                if(aflag[k1])
                {
                    if(j3 == 167)
                        bytevector.putByte(200);
                    else
                    if(j3 == 168)
                    {
                        bytevector.putByte(201);
                    } else
                    {
                        bytevector.putByte(j3 > 166 ? j3 ^ 1 : (j3 + 1 ^ 1) - 1);
                        bytevector.putShort(8);
                        bytevector.putByte(200);
                        k6 -= 3;
                    }
                    bytevector.putInt(k6);
                } else
                {
                    bytevector.putByte(j3);
                    bytevector.putShort(k6);
                }
                k1 += 3;
                break;

            case 10: // '\n'
                int j4 = k1 + a(abyte0, k1 + 1);
                int l6 = a(ai, ai1, k1, j4);
                bytevector.putByte(j3);
                bytevector.putInt(l6);
                k1 += 5;
                break;

            case 14: // '\016'
                int j8 = k1;
                k1 = (k1 + 4) - (j8 & 3);
                bytevector.putByte(170);
                bytevector.putByteArray(null, 0, (4 - bytevector.b % 4) % 4);
                int k4 = j8 + a(abyte0, k1);
                k1 += 4;
                int i7 = a(ai, ai1, j8, k4);
                bytevector.putInt(i7);
                int l8 = a(abyte0, k1);
                k1 += 4;
                bytevector.putInt(l8);
                l8 = (a(abyte0, k1) - l8) + 1;
                k1 += 4;
                bytevector.putInt(a(abyte0, k1 - 4));
                while(l8 > 0) 
                {
                    int l4 = j8 + a(abyte0, k1);
                    k1 += 4;
                    int j7 = a(ai, ai1, j8, l4);
                    bytevector.putInt(j7);
                    l8--;
                }
                break;

            case 15: // '\017'
                int k8 = k1;
                k1 = (k1 + 4) - (k8 & 3);
                bytevector.putByte(171);
                bytevector.putByteArray(null, 0, (4 - bytevector.b % 4) % 4);
                int i5 = k8 + a(abyte0, k1);
                k1 += 4;
                int k7 = a(ai, ai1, k8, i5);
                bytevector.putInt(k7);
                int i9 = a(abyte0, k1);
                k1 += 4;
                bytevector.putInt(i9);
                while(i9 > 0) 
                {
                    bytevector.putInt(a(abyte0, k1));
                    k1 += 4;
                    int j5 = k8 + a(abyte0, k1);
                    k1 += 4;
                    int l7 = a(ai, ai1, k8, j5);
                    bytevector.putInt(l7);
                    i9--;
                }
                break;

            case 17: // '\021'
                int k3 = abyte0[k1 + 1] & 0xff;
                if(k3 == 132)
                {
                    bytevector.putByteArray(abyte0, k1, 6);
                    k1 += 6;
                } else
                {
                    bytevector.putByteArray(abyte0, k1, 4);
                    k1 += 4;
                }
                break;

            case 1: // '\001'
            case 3: // '\003'
            case 11: // '\013'
                bytevector.putByteArray(abyte0, k1, 2);
                k1 += 2;
                break;

            case 2: // '\002'
            case 5: // '\005'
            case 6: // '\006'
            case 12: // '\f'
            case 13: // '\r'
                bytevector.putByteArray(abyte0, k1, 3);
                k1 += 3;
                break;

            case 7: // '\007'
            case 8: // '\b'
                bytevector.putByteArray(abyte0, k1, 5);
                k1 += 5;
                break;

            case 16: // '\020'
            default:
                bytevector.putByteArray(abyte0, k1, 4);
                k1 += 4;
                break;
            }
        } while(true);
        if(M == 0)
        {
            for(Label label = N; label != null; label = label.i)
            {
                int l1 = label.c - 3;
                if(l1 >= 0 && aflag[l1])
                    label.a |= 0x10;
                a(ai, ai1, label);
            }

            if(b.H != null)
            {
                for(int j9 = 0; j9 < b.H.length; j9++)
                {
                    Item item = b.H[j9];
                    if(item != null && item.b == 31)
                        item.c = a(ai, ai1, 0, item.c);
                }

            }
        } else
        if(u > 0)
            b.L = true;
        for(Handler handler = B; handler != null; handler = handler.f)
        {
            a(ai, ai1, handler.a);
            a(ai, ai1, handler.b);
            a(ai, ai1, handler.c);
        }

        for(int k9 = 0; k9 < 2; k9++)
        {
            ByteVector bytevector1 = k9 != 0 ? G : E;
            if(bytevector1 == null)
                continue;
            byte abyte1[] = bytevector1.a;
            for(int i2 = 0; i2 < bytevector1.b; i2 += 10)
            {
                int k5 = c(abyte1, i2);
                int i8 = a(ai, ai1, 0, k5);
                a(abyte1, i2, i8);
                k5 += c(abyte1, i2 + 2);
                i8 = a(ai, ai1, 0, k5) - i8;
                a(abyte1, i2 + 2, i8);
            }

        }

        if(I != null)
        {
            byte abyte2[] = I.a;
            for(int j2 = 0; j2 < I.b; j2 += 4)
                a(abyte2, j2, a(ai, ai1, 0, c(abyte2, j2)));

        }
        for(Attribute attribute = J; attribute != null; attribute = attribute.a)
        {
            Label alabel[] = attribute.getLabels();
            if(alabel == null)
                continue;
            for(int l9 = alabel.length - 1; l9 >= 0; l9--)
                a(ai, ai1, alabel[l9]);

        }

        r = bytevector;
    }

    static int c(byte abyte0[], int i1)
    {
        return (abyte0[i1] & 0xff) << 8 | abyte0[i1 + 1] & 0xff;
    }

    static short b(byte abyte0[], int i1)
    {
        return (short)((abyte0[i1] & 0xff) << 8 | abyte0[i1 + 1] & 0xff);
    }

    static int a(byte abyte0[], int i1)
    {
        return (abyte0[i1] & 0xff) << 24 | (abyte0[i1 + 1] & 0xff) << 16 | (abyte0[i1 + 2] & 0xff) << 8 | abyte0[i1 + 3] & 0xff;
    }

    static void a(byte abyte0[], int i1, int j1)
    {
        abyte0[i1] = (byte)(j1 >>> 8);
        abyte0[i1 + 1] = (byte)j1;
    }

    static int a(int ai[], int ai1[], int i1, int j1)
    {
        int k1 = j1 - i1;
        for(int l1 = 0; l1 < ai.length; l1++)
        {
            if(i1 < ai[l1] && ai[l1] <= j1)
            {
                k1 += ai1[l1];
                continue;
            }
            if(j1 < ai[l1] && ai[l1] <= i1)
                k1 -= ai1[l1];
        }

        return k1;
    }

    static void a(int ai[], int ai1[], Label label)
    {
        if((label.a & 4) == 0)
        {
            label.c = a(ai, ai1, 0, label.c);
            label.a |= 4;
        }
    }

    final ClassWriter b;
    private int c;
    private final int d;
    private final int e;
    private final String f;
    String g;
    int h;
    int i;
    int j;
    int k[];
    private ByteVector l;
    private AnnotationWriter m;
    private AnnotationWriter n;
    private AnnotationWriter U;
    private AnnotationWriter V;
    private AnnotationWriter o[];
    private AnnotationWriter p[];
    private int S;
    private Attribute q;
    private ByteVector r;
    private int s;
    private int t;
    private int T;
    private int u;
    private ByteVector v;
    private int w;
    private int x[];
    private int z[];
    private int A;
    private Handler B;
    private Handler C;
    private int Z;
    private ByteVector $;
    private int D;
    private ByteVector E;
    private int F;
    private ByteVector G;
    private int H;
    private ByteVector I;
    private int Y;
    private AnnotationWriter W;
    private AnnotationWriter X;
    private Attribute J;
    private boolean K;
    private int L;
    private final int M;
    private Label N;
    private Label O;
    private Label P;
    private int Q;
    private int R;
}
