// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MillerUpdatingRegression.java

package org.apache.commons.math3.stat.regression;

import java.util.Arrays;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.stat.regression:
//            ModelSpecificationException, RegressionResults, UpdatingMultipleLinearRegression

public class MillerUpdatingRegression
    implements UpdatingMultipleLinearRegression
{

    private MillerUpdatingRegression()
    {
        this(-1, false, (0.0D / 0.0D));
    }

    public MillerUpdatingRegression(int numberOfVariables, boolean includeConstant, double errorTolerance)
        throws ModelSpecificationException
    {
        nobs = 0L;
        sserr = 0.0D;
        rss_set = false;
        tol_set = false;
        sumy = 0.0D;
        sumsqy = 0.0D;
        if(numberOfVariables < 1)
            throw new ModelSpecificationException(LocalizedFormats.NO_REGRESSORS, new Object[0]);
        if(includeConstant)
            nvars = numberOfVariables + 1;
        else
            nvars = numberOfVariables;
        hasIntercept = includeConstant;
        nobs = 0L;
        d = new double[nvars];
        rhs = new double[nvars];
        r = new double[(nvars * (nvars - 1)) / 2];
        tol = new double[nvars];
        rss = new double[nvars];
        vorder = new int[nvars];
        x_sing = new double[nvars];
        work_sing = new double[nvars];
        work_tolset = new double[nvars];
        lindep = new boolean[nvars];
        for(int i = 0; i < nvars; i++)
            vorder[i] = i;

        if(errorTolerance > 0.0D)
            epsilon = errorTolerance;
        else
            epsilon = -errorTolerance;
    }

    public MillerUpdatingRegression(int numberOfVariables, boolean includeConstant)
        throws ModelSpecificationException
    {
        this(numberOfVariables, includeConstant, Precision.EPSILON);
    }

    public boolean hasIntercept()
    {
        return hasIntercept;
    }

    public long getN()
    {
        return nobs;
    }

    public void addObservation(double x[], double y)
        throws ModelSpecificationException
    {
        if(!hasIntercept && x.length != nvars || hasIntercept && x.length + 1 != nvars)
            throw new ModelSpecificationException(LocalizedFormats.INVALID_REGRESSION_OBSERVATION, new Object[] {
                Integer.valueOf(x.length), Integer.valueOf(nvars)
            });
        if(!hasIntercept)
        {
            include(MathArrays.copyOf(x, x.length), 1.0D, y);
        } else
        {
            double tmp[] = new double[x.length + 1];
            System.arraycopy(x, 0, tmp, 1, x.length);
            tmp[0] = 1.0D;
            include(tmp, 1.0D, y);
        }
        nobs++;
    }

    public void addObservations(double x[][], double y[])
        throws ModelSpecificationException
    {
        if(x == null || y == null || x.length != y.length)
            throw new ModelSpecificationException(LocalizedFormats.DIMENSIONS_MISMATCH_SIMPLE, new Object[] {
                Integer.valueOf(x != null ? x.length : 0), Integer.valueOf(y != null ? y.length : 0)
            });
        if(x.length == 0)
            throw new ModelSpecificationException(LocalizedFormats.NO_DATA, new Object[0]);
        if(x[0].length + 1 > x.length)
            throw new ModelSpecificationException(LocalizedFormats.NOT_ENOUGH_DATA_FOR_NUMBER_OF_PREDICTORS, new Object[] {
                Integer.valueOf(x.length), Integer.valueOf(x[0].length)
            });
        for(int i = 0; i < x.length; i++)
            addObservation(x[i], y[i]);

    }

    private void include(double x[], double wi, double yi)
    {
        int nextr = 0;
        double w = wi;
        double y = yi;
        rss_set = false;
        sumy = smartAdd(yi, sumy);
        sumsqy = smartAdd(sumsqy, yi * yi);
        for(int i = 0; i < x.length; i++)
        {
            if(w == 0.0D)
                return;
            double xi = x[i];
            if(xi == 0.0D)
            {
                nextr += nvars - i - 1;
                continue;
            }
            double di = d[i];
            double wxi = w * xi;
            double _w = w;
            double dpi;
            if(di != 0.0D)
            {
                dpi = smartAdd(di, wxi * xi);
                double tmp = (wxi * xi) / di;
                if(FastMath.abs(tmp) > Precision.EPSILON)
                    w = (di * w) / dpi;
            } else
            {
                dpi = wxi * xi;
                w = 0.0D;
            }
            d[i] = dpi;
            double xk;
            for(int k = i + 1; k < nvars; k++)
            {
                xk = x[k];
                x[k] = smartAdd(xk, -xi * r[nextr]);
                if(di != 0.0D)
                    r[nextr] = smartAdd(di * r[nextr], _w * xi * xk) / dpi;
                else
                    r[nextr] = xk / xi;
                nextr++;
            }

            xk = y;
            y = smartAdd(xk, -xi * rhs[i]);
            if(di != 0.0D)
                rhs[i] = smartAdd(di * rhs[i], wxi * xk) / dpi;
            else
                rhs[i] = xk / xi;
        }

        sserr = smartAdd(sserr, w * y * y);
    }

    private double smartAdd(double a, double b)
    {
        double _a = FastMath.abs(a);
        double _b = FastMath.abs(b);
        double eps;
        if(_a > _b)
        {
            eps = _a * Precision.EPSILON;
            if(_b > eps)
                return a + b;
            else
                return a;
        }
        eps = _b * Precision.EPSILON;
        if(_a > eps)
            return a + b;
        else
            return b;
    }

    public void clear()
    {
        Arrays.fill(d, 0.0D);
        Arrays.fill(rhs, 0.0D);
        Arrays.fill(r, 0.0D);
        Arrays.fill(tol, 0.0D);
        Arrays.fill(rss, 0.0D);
        Arrays.fill(work_tolset, 0.0D);
        Arrays.fill(work_sing, 0.0D);
        Arrays.fill(x_sing, 0.0D);
        Arrays.fill(lindep, false);
        for(int i = 0; i < nvars; i++)
            vorder[i] = i;

        nobs = 0L;
        sserr = 0.0D;
        sumy = 0.0D;
        sumsqy = 0.0D;
        rss_set = false;
        tol_set = false;
    }

    private void tolset()
    {
        double eps = epsilon;
        for(int i = 0; i < nvars; i++)
            work_tolset[i] = FastMath.sqrt(d[i]);

        tol[0] = eps * work_tolset[0];
        for(int col = 1; col < nvars; col++)
        {
            int pos = col - 1;
            double total = work_tolset[col];
            for(int row = 0; row < col; row++)
            {
                total += FastMath.abs(r[pos]) * work_tolset[row];
                pos += nvars - row - 2;
            }

            tol[col] = eps * total;
        }

        tol_set = true;
    }

    private double[] regcf(int nreq)
        throws ModelSpecificationException
    {
        if(nreq < 1)
            throw new ModelSpecificationException(LocalizedFormats.NO_REGRESSORS, new Object[0]);
        if(nreq > nvars)
            throw new ModelSpecificationException(LocalizedFormats.TOO_MANY_REGRESSORS, new Object[] {
                Integer.valueOf(nreq), Integer.valueOf(nvars)
            });
        if(!tol_set)
            tolset();
        double ret[] = new double[nreq];
        boolean rankProblem = false;
        for(int i = nreq - 1; i > -1; i--)
        {
            if(FastMath.sqrt(d[i]) < tol[i])
            {
                ret[i] = 0.0D;
                d[i] = 0.0D;
                rankProblem = true;
                continue;
            }
            ret[i] = rhs[i];
            int nextr = (i * ((nvars + nvars) - i - 1)) / 2;
            for(int j = i + 1; j < nreq; j++)
            {
                ret[i] = smartAdd(ret[i], -r[nextr] * ret[j]);
                nextr++;
            }

        }

        if(rankProblem)
        {
            for(int i = 0; i < nreq; i++)
                if(lindep[i])
                    ret[i] = (0.0D / 0.0D);

        }
        return ret;
    }

    private void singcheck()
    {
        for(int i = 0; i < nvars; i++)
            work_sing[i] = FastMath.sqrt(d[i]);

        for(int col = 0; col < nvars; col++)
        {
            double temp = tol[col];
            int pos = col - 1;
            for(int row = 0; row < col - 1; row++)
            {
                if(FastMath.abs(r[pos]) * work_sing[row] < temp)
                    r[pos] = 0.0D;
                pos += nvars - row - 2;
            }

            lindep[col] = false;
            if(work_sing[col] >= temp)
                continue;
            lindep[col] = true;
            if(col < nvars - 1)
            {
                Arrays.fill(x_sing, 0.0D);
                int _pi = (col * ((nvars + nvars) - col - 1)) / 2;
                for(int _xi = col + 1; _xi < nvars;)
                {
                    x_sing[_xi] = r[_pi];
                    r[_pi] = 0.0D;
                    _xi++;
                    _pi++;
                }

                double y = rhs[col];
                double weight = d[col];
                d[col] = 0.0D;
                rhs[col] = 0.0D;
                include(x_sing, weight, y);
            } else
            {
                sserr += d[col] * rhs[col] * rhs[col];
            }
        }

    }

    private void ss()
    {
        double total = sserr;
        rss[nvars - 1] = sserr;
        for(int i = nvars - 1; i > 0; i--)
        {
            total += d[i] * rhs[i] * rhs[i];
            rss[i - 1] = total;
        }

        rss_set = true;
    }

    private double[] cov(int nreq)
    {
        if(nobs <= (long)nreq)
            return null;
        double rnk = 0.0D;
        for(int i = 0; i < nreq; i++)
            if(!lindep[i])
                rnk++;

        double var = rss[nreq - 1] / ((double)nobs - rnk);
        double rinv[] = new double[(nreq * (nreq - 1)) / 2];
        inverse(rinv, nreq);
        double covmat[] = new double[(nreq * (nreq + 1)) / 2];
        Arrays.fill(covmat, (0.0D / 0.0D));
        int start = 0;
        double total = 0.0D;
        for(int row = 0; row < nreq; row++)
        {
            int pos2 = start;
            if(!lindep[row])
            {
                for(int col = row; col < nreq; col++)
                    if(!lindep[col])
                    {
                        int pos1 = (start + col) - row;
                        if(row == col)
                            total = 1.0D / d[col];
                        else
                            total = rinv[pos1 - 1] / d[col];
                        for(int k = col + 1; k < nreq; k++)
                        {
                            if(!lindep[k])
                                total += (rinv[pos1] * rinv[pos2]) / d[k];
                            pos1++;
                            pos2++;
                        }

                        covmat[((col + 1) * col) / 2 + row] = total * var;
                    } else
                    {
                        pos2 += nreq - col - 1;
                    }

            }
            start += nreq - row - 1;
        }

        return covmat;
    }

    private void inverse(double rinv[], int nreq)
    {
        int pos = (nreq * (nreq - 1)) / 2 - 1;
        int pos1 = -1;
        int pos2 = -1;
        double total = 0.0D;
        Arrays.fill(rinv, (0.0D / 0.0D));
label0:
        for(int row = nreq - 1; row > 0; row--)
        {
            if(!lindep[row])
            {
                int start = ((row - 1) * ((nvars + nvars) - row)) / 2;
                int col = nreq;
                do
                {
                    if(col <= row)
                        continue label0;
                    pos1 = start;
                    pos2 = pos;
                    total = 0.0D;
                    for(int k = row; k < col - 1; k++)
                    {
                        pos2 += nreq - k - 1;
                        if(!lindep[k])
                            total += -r[pos1] * rinv[pos2];
                        pos1++;
                    }

                    rinv[pos] = total - r[pos1];
                    pos--;
                    col--;
                } while(true);
            }
            pos -= nreq - row;
        }

    }

    public double[] getPartialCorrelations(int in)
    {
        double output[] = new double[(((nvars - in) + 1) * (nvars - in)) / 2];
        int rms_off = -in;
        int wrk_off = -(in + 1);
        double rms[] = new double[nvars - in];
        double work[] = new double[nvars - in - 1];
        int offXX = ((nvars - in) * (nvars - in - 1)) / 2;
        if(in < -1 || in >= nvars)
            return null;
        int nvm = nvars - 1;
        int base_pos = r.length - ((nvm - in) * ((nvm - in) + 1)) / 2;
        if(d[in] > 0.0D)
            rms[in + rms_off] = 1.0D / FastMath.sqrt(d[in]);
        int pos;
        for(int col = in + 1; col < nvars; col++)
        {
            pos = (base_pos + col) - 1 - in;
            double sumxx = d[col];
            for(int row = in; row < col; row++)
            {
                sumxx += d[row] * r[pos] * r[pos];
                pos += nvars - row - 2;
            }

            if(sumxx > 0.0D)
                rms[col + rms_off] = 1.0D / FastMath.sqrt(sumxx);
            else
                rms[col + rms_off] = 0.0D;
        }

        double sumyy = sserr;
        for(int row = in; row < nvars; row++)
            sumyy += d[row] * rhs[row] * rhs[row];

        if(sumyy > 0.0D)
            sumyy = 1.0D / FastMath.sqrt(sumyy);
        pos = 0;
        for(int col1 = in; col1 < nvars; col1++)
        {
            double sumxy = 0.0D;
            Arrays.fill(work, 0.0D);
            int pos1 = (base_pos + col1) - in - 1;
            int pos2;
            for(int row = in; row < col1; row++)
            {
                pos2 = pos1 + 1;
                for(int col2 = col1 + 1; col2 < nvars; col2++)
                {
                    work[col2 + wrk_off] += d[row] * r[pos1] * r[pos2];
                    pos2++;
                }

                sumxy += d[row] * r[pos1] * rhs[row];
                pos1 += nvars - row - 2;
            }

            pos2 = pos1 + 1;
            for(int col2 = col1 + 1; col2 < nvars; col2++)
            {
                work[col2 + wrk_off] += d[col1] * r[pos2];
                pos2++;
                output[(((col2 - 1 - in) * (col2 - in)) / 2 + col1) - in] = work[col2 + wrk_off] * rms[col1 + rms_off] * rms[col2 + rms_off];
                pos++;
            }

            sumxy += d[col1] * rhs[col1];
            output[col1 + rms_off + offXX] = sumxy * rms[col1 + rms_off] * sumyy;
        }

        return output;
    }

    private void vmove(int from, int to)
    {
        boolean bSkipTo40 = false;
        if(from == to)
            return;
        if(!rss_set)
            ss();
        int count = 0;
        int first;
        int inc;
        if(from < to)
        {
            first = from;
            inc = 1;
            count = to - from;
        } else
        {
            first = from - 1;
            inc = -1;
            count = from - to;
        }
        int m = first;
        for(int idx = 0; idx < count; idx++)
        {
            int m1 = (m * ((nvars + nvars) - m - 1)) / 2;
            int m2 = (m1 + nvars) - m - 1;
            int mp1 = m + 1;
            double d1 = d[m];
            double d2 = d[mp1];
            double X;
            if(d1 > epsilon || d2 > epsilon)
            {
                X = r[m1];
                if(FastMath.abs(X) * FastMath.sqrt(d1) < tol[mp1])
                    X = 0.0D;
                if(d1 < epsilon || FastMath.abs(X) < epsilon)
                {
                    d[m] = d2;
                    d[mp1] = d1;
                    r[m1] = 0.0D;
                    for(int col = m + 2; col < nvars; col++)
                    {
                        m1++;
                        X = r[m1];
                        r[m1] = r[m2];
                        r[m2] = X;
                        m2++;
                    }

                    X = rhs[m];
                    rhs[m] = rhs[mp1];
                    rhs[mp1] = X;
                    bSkipTo40 = true;
                } else
                if(d2 < epsilon)
                {
                    d[m] = d1 * X * X;
                    r[m1] = 1.0D / X;
                    for(int _i = m1 + 1; _i < (m1 + nvars) - m - 1; _i++)
                        r[_i] /= X;

                    rhs[m] /= X;
                    bSkipTo40 = true;
                }
                if(!bSkipTo40)
                {
                    double d1new = d2 + d1 * X * X;
                    double cbar = d2 / d1new;
                    double sbar = (X * d1) / d1new;
                    double d2new = d1 * cbar;
                    d[m] = d1new;
                    d[mp1] = d2new;
                    r[m1] = sbar;
                    double Y;
                    for(int col = m + 2; col < nvars; col++)
                    {
                        m1++;
                        Y = r[m1];
                        r[m1] = cbar * r[m2] + sbar * Y;
                        r[m2] = Y - X * r[m2];
                        m2++;
                    }

                    Y = rhs[m];
                    rhs[m] = cbar * rhs[mp1] + sbar * Y;
                    rhs[mp1] = Y - X * rhs[mp1];
                }
            }
            if(m > 0)
            {
                int pos = m;
                for(int row = 0; row < m; row++)
                {
                    X = r[pos];
                    r[pos] = r[pos - 1];
                    r[pos - 1] = X;
                    pos += nvars - row - 2;
                }

            }
            m1 = vorder[m];
            vorder[m] = vorder[mp1];
            vorder[mp1] = m1;
            X = tol[m];
            tol[m] = tol[mp1];
            tol[mp1] = X;
            rss[m] = rss[mp1] + d[mp1] * rhs[mp1] * rhs[mp1];
            m += inc;
        }

    }

    private int reorderRegressors(int list[], int pos1)
    {
        if(list.length < 1 || list.length > (nvars + 1) - pos1)
            return -1;
        int next = pos1;
label0:
        for(int i = pos1; i < nvars; i++)
        {
            int l = vorder[i];
            int j = 0;
            do
            {
                if(j >= list.length)
                    continue label0;
                if(l == list[j] && i > next)
                {
                    vmove(i, next);
                    if(++next >= list.length + pos1)
                        return 0;
                    continue label0;
                }
                j++;
            } while(true);
        }

        return 0;
    }

    public double getDiagonalOfHatMatrix(double row_data[])
    {
        double wk[] = new double[nvars];
        if(row_data.length > nvars)
            return (0.0D / 0.0D);
        double xrow[];
        if(hasIntercept)
        {
            xrow = new double[row_data.length + 1];
            xrow[0] = 1.0D;
            System.arraycopy(row_data, 0, xrow, 1, row_data.length);
        } else
        {
            xrow = row_data;
        }
        double hii = 0.0D;
        for(int col = 0; col < xrow.length; col++)
        {
            if(FastMath.sqrt(d[col]) < tol[col])
            {
                wk[col] = 0.0D;
                continue;
            }
            int pos = col - 1;
            double total = xrow[col];
            for(int row = 0; row < col; row++)
            {
                total = smartAdd(total, -wk[row] * r[pos]);
                pos += nvars - row - 2;
            }

            wk[col] = total;
            hii = smartAdd(hii, (total * total) / d[col]);
        }

        return hii;
    }

    public int[] getOrderOfRegressors()
    {
        return MathArrays.copyOf(vorder);
    }

    public RegressionResults regress()
        throws ModelSpecificationException
    {
        return regress(nvars);
    }

    public RegressionResults regress(int numberOfRegressors)
        throws ModelSpecificationException
    {
        if(nobs <= (long)numberOfRegressors)
            throw new ModelSpecificationException(LocalizedFormats.NOT_ENOUGH_DATA_FOR_NUMBER_OF_PREDICTORS, new Object[] {
                Long.valueOf(nobs), Integer.valueOf(numberOfRegressors)
            });
        if(numberOfRegressors > nvars)
            throw new ModelSpecificationException(LocalizedFormats.TOO_MANY_REGRESSORS, new Object[] {
                Integer.valueOf(numberOfRegressors), Integer.valueOf(nvars)
            });
        tolset();
        singcheck();
        double beta[] = regcf(numberOfRegressors);
        ss();
        double cov[] = cov(numberOfRegressors);
        int rnk = 0;
        for(int i = 0; i < lindep.length; i++)
            if(!lindep[i])
                rnk++;

        boolean needsReorder = false;
        int i = 0;
        do
        {
            if(i >= numberOfRegressors)
                break;
            if(vorder[i] != i)
            {
                needsReorder = true;
                break;
            }
            i++;
        } while(true);
        if(!needsReorder)
            return new RegressionResults(beta, new double[][] {
                cov
            }, true, nobs, rnk, sumy, sumsqy, sserr, hasIntercept, false);
        double betaNew[] = new double[beta.length];
        double covNew[] = new double[cov.length];
        int newIndices[] = new int[beta.length];
        for(int i = 0; i < nvars; i++)
        {
            for(int j = 0; j < numberOfRegressors; j++)
                if(vorder[j] == i)
                {
                    betaNew[i] = beta[j];
                    newIndices[i] = j;
                }

        }

        int idx1 = 0;
        for(int i = 0; i < beta.length; i++)
        {
            int _i = newIndices[i];
            for(int j = 0; j <= i;)
            {
                int _j = newIndices[j];
                int idx2;
                if(_i > _j)
                    idx2 = (_i * (_i + 1)) / 2 + _j;
                else
                    idx2 = (_j * (_j + 1)) / 2 + _i;
                covNew[idx1] = cov[idx2];
                j++;
                idx1++;
            }

        }

        return new RegressionResults(betaNew, new double[][] {
            covNew
        }, true, nobs, rnk, sumy, sumsqy, sserr, hasIntercept, false);
    }

    public RegressionResults regress(int variablesToInclude[])
        throws ModelSpecificationException
    {
        if(variablesToInclude.length > nvars)
            throw new ModelSpecificationException(LocalizedFormats.TOO_MANY_REGRESSORS, new Object[] {
                Integer.valueOf(variablesToInclude.length), Integer.valueOf(nvars)
            });
        if(nobs <= (long)nvars)
            throw new ModelSpecificationException(LocalizedFormats.NOT_ENOUGH_DATA_FOR_NUMBER_OF_PREDICTORS, new Object[] {
                Long.valueOf(nobs), Integer.valueOf(nvars)
            });
        Arrays.sort(variablesToInclude);
        int iExclude = 0;
        for(int i = 0; i < variablesToInclude.length; i++)
        {
            if(i >= nvars)
                throw new ModelSpecificationException(LocalizedFormats.INDEX_LARGER_THAN_MAX, new Object[] {
                    Integer.valueOf(i), Integer.valueOf(nvars)
                });
            if(i > 0 && variablesToInclude[i] == variablesToInclude[i - 1])
            {
                variablesToInclude[i] = -1;
                iExclude++;
            }
        }

        int series[];
        if(iExclude > 0)
        {
            int j = 0;
            series = new int[variablesToInclude.length - iExclude];
            for(int i = 0; i < variablesToInclude.length; i++)
                if(variablesToInclude[i] > -1)
                {
                    series[j] = variablesToInclude[i];
                    j++;
                }

        } else
        {
            series = variablesToInclude;
        }
        reorderRegressors(series, 0);
        tolset();
        singcheck();
        double beta[] = regcf(series.length);
        ss();
        double cov[] = cov(series.length);
        int rnk = 0;
        for(int i = 0; i < lindep.length; i++)
            if(!lindep[i])
                rnk++;

        boolean needsReorder = false;
        int i = 0;
        do
        {
            if(i >= nvars)
                break;
            if(vorder[i] != series[i])
            {
                needsReorder = true;
                break;
            }
            i++;
        } while(true);
        if(!needsReorder)
            return new RegressionResults(beta, new double[][] {
                cov
            }, true, nobs, rnk, sumy, sumsqy, sserr, hasIntercept, false);
        double betaNew[] = new double[beta.length];
        int newIndices[] = new int[beta.length];
        for(int i = 0; i < series.length; i++)
        {
            for(int j = 0; j < vorder.length; j++)
                if(vorder[j] == series[i])
                {
                    betaNew[i] = beta[j];
                    newIndices[i] = j;
                }

        }

        double covNew[] = new double[cov.length];
        int idx1 = 0;
        for(int i = 0; i < beta.length; i++)
        {
            int _i = newIndices[i];
            for(int j = 0; j <= i;)
            {
                int _j = newIndices[j];
                int idx2;
                if(_i > _j)
                    idx2 = (_i * (_i + 1)) / 2 + _j;
                else
                    idx2 = (_j * (_j + 1)) / 2 + _i;
                covNew[idx1] = cov[idx2];
                j++;
                idx1++;
            }

        }

        return new RegressionResults(betaNew, new double[][] {
            covNew
        }, true, nobs, rnk, sumy, sumsqy, sserr, hasIntercept, false);
    }

    private final int nvars;
    private final double d[];
    private final double rhs[];
    private final double r[];
    private final double tol[];
    private final double rss[];
    private final int vorder[];
    private final double work_tolset[];
    private long nobs;
    private double sserr;
    private boolean rss_set;
    private boolean tol_set;
    private final boolean lindep[];
    private final double x_sing[];
    private final double work_sing[];
    private double sumy;
    private double sumsqy;
    private boolean hasIntercept;
    private final double epsilon;
}
