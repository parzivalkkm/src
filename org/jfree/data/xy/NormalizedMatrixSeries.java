// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NormalizedMatrixSeries.java

package org.jfree.data.xy;


// Referenced classes of package org.jfree.data.xy:
//            MatrixSeries

public class NormalizedMatrixSeries extends MatrixSeries
{

    public NormalizedMatrixSeries(String name, int rows, int columns)
    {
        super(name, rows, columns);
        m_scaleFactor = 1.0D;
        m_totalSum = 4.9406564584124654E-324D;
    }

    public Number getItem(int itemIndex)
    {
        int i = getItemRow(itemIndex);
        int j = getItemColumn(itemIndex);
        double mij = get(i, j) * m_scaleFactor;
        Number n = new Double(mij / m_totalSum);
        return n;
    }

    public void setScaleFactor(double factor)
    {
        m_scaleFactor = factor;
    }

    public double getScaleFactor()
    {
        return m_scaleFactor;
    }

    public void update(int i, int j, double mij)
    {
        m_totalSum -= get(i, j);
        m_totalSum += mij;
        super.update(i, j, mij);
    }

    public void zeroAll()
    {
        m_totalSum = 0.0D;
        super.zeroAll();
    }

    public static final double DEFAULT_SCALE_FACTOR = 1D;
    private double m_scaleFactor;
    private double m_totalSum;
}
