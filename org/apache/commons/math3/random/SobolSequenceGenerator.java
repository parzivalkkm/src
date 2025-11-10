// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SobolSequenceGenerator.java

package org.apache.commons.math3.random;

import java.io.*;
import java.nio.charset.Charset;
import java.util.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.random:
//            RandomVectorGenerator

public class SobolSequenceGenerator
    implements RandomVectorGenerator
{

    public SobolSequenceGenerator(int dimension)
        throws OutOfRangeException
    {
        InputStream is;
        count = 0;
        if(dimension < 1 || dimension > 1000)
            throw new OutOfRangeException(Integer.valueOf(dimension), Integer.valueOf(1), Integer.valueOf(1000));
        is = getClass().getResourceAsStream("/assets/org/apache/commons/math3/random/new-joe-kuo-6.1000");
        if(is == null)
            throw new MathInternalError();
        this.dimension = dimension;
        direction = new long[dimension][53];
        x = new long[dimension];
        try
        {
            initFromStream(is);
        }
        catch(IOException e)
        {
            throw new MathInternalError();
        }
        catch(MathParseException e)
        {
            throw new MathInternalError();
        }
        try
        {
            is.close();
        }
        catch(IOException e) { }
        break MISSING_BLOCK_LABEL_137;
        Exception exception;
        exception;
        try
        {
            is.close();
        }
        catch(IOException e) { }
        throw exception;
    }

    public SobolSequenceGenerator(int dimension, InputStream is)
        throws NotStrictlyPositiveException, MathParseException, IOException
    {
        count = 0;
        if(dimension < 1)
            throw new NotStrictlyPositiveException(Integer.valueOf(dimension));
        this.dimension = dimension;
        direction = new long[dimension][53];
        x = new long[dimension];
        int lastDimension = initFromStream(is);
        if(lastDimension < dimension)
            throw new OutOfRangeException(Integer.valueOf(dimension), Integer.valueOf(1), Integer.valueOf(lastDimension));
        else
            return;
    }

    private int initFromStream(InputStream is)
        throws MathParseException, IOException
    {
        BufferedReader reader;
        int dim;
        for(int i = 1; i <= 52; i++)
            direction[0][i] = 1L << 52 - i;

        Charset charset = Charset.forName("US-ASCII");
        reader = new BufferedReader(new InputStreamReader(is, charset));
        dim = -1;
        int lineNumber;
        int index;
        String line;
        reader.readLine();
        lineNumber = 2;
        index = 1;
        line = null;
_L1:
        StringTokenizer st;
        if((line = reader.readLine()) == null)
            break MISSING_BLOCK_LABEL_243;
        st = new StringTokenizer(line, " ");
        int j;
        try
        {
            dim = Integer.parseInt(st.nextToken());
            if(dim >= 2 && dim <= dimension)
            {
                int s = Integer.parseInt(st.nextToken());
                int a = Integer.parseInt(st.nextToken());
                int m[] = new int[s + 1];
                for(int i = 1; i <= s; i++)
                    m[i] = Integer.parseInt(st.nextToken());

                initDirectionVector(index++, a, m);
            }
            if(dim <= dimension)
                break MISSING_BLOCK_LABEL_237;
            j = dim;
        }
        catch(NoSuchElementException e)
        {
            throw new MathParseException(line, lineNumber);
        }
        catch(NumberFormatException e)
        {
            throw new MathParseException(line, lineNumber);
        }
        reader.close();
        return j;
        lineNumber++;
          goto _L1
        reader.close();
        break MISSING_BLOCK_LABEL_259;
        Exception exception;
        exception;
        reader.close();
        throw exception;
        return dim;
    }

    private void initDirectionVector(int d, int a, int m[])
    {
        int s = m.length - 1;
        for(int i = 1; i <= s; i++)
            direction[d][i] = (long)m[i] << 52 - i;

        for(int i = s + 1; i <= 52; i++)
        {
            direction[d][i] = direction[d][i - s] ^ direction[d][i - s] >> s;
            for(int k = 1; k <= s - 1; k++)
                direction[d][i] ^= (long)(a >> s - 1 - k & 1) * direction[d][i - k];

        }

    }

    public double[] nextVector()
    {
        double v[] = new double[dimension];
        if(count == 0)
        {
            count++;
            return v;
        }
        int c = 1;
        for(int value = count - 1; (value & 1) == 1;)
        {
            value >>= 1;
            c++;
        }

        for(int i = 0; i < dimension; i++)
        {
            x[i] ^= direction[i][c];
            v[i] = (double)x[i] / SCALE;
        }

        count++;
        return v;
    }

    public double[] skipTo(int index)
        throws NotPositiveException
    {
        if(index == 0)
        {
            Arrays.fill(x, 0L);
        } else
        {
            int i = index - 1;
            long grayCode = i ^ i >> 1;
            for(int j = 0; j < dimension; j++)
            {
                long result = 0L;
                int k = 1;
                do
                {
                    if(k > 52)
                        break;
                    long shift = grayCode >> k - 1;
                    if(shift == 0L)
                        break;
                    long ik = shift & 1L;
                    result ^= ik * direction[j][k];
                    k++;
                } while(true);
                x[j] = result;
            }

        }
        count = index;
        return nextVector();
    }

    public int getNextIndex()
    {
        return count;
    }

    private static final int BITS = 52;
    private static final double SCALE = FastMath.pow(2D, 52);
    private static final int MAX_DIMENSION = 1000;
    private static final String RESOURCE_NAME = "/assets/org/apache/commons/math3/random/new-joe-kuo-6.1000";
    private static final String FILE_CHARSET = "US-ASCII";
    private final int dimension;
    private int count;
    private final long direction[][];
    private final long x[];

}
