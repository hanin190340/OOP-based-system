public class ScientificCalculator {

    private double lastResult;

    public double getLastResult() {
        return lastResult;
    }

    public void setLastResult(double lastResult) {
        this.lastResult = lastResult;
    }

    public double add(double a, double b) {
        double result = a + b;
        setLastResult(result);
        return lastResult;
    }

    public double subtract(double a, double b) {
        double result = a - b;
        setLastResult(result);
        return lastResult;
    }

    public double multiply(double a, double b) {
        double result = a * b;
        setLastResult(result);
        return lastResult;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        double result = a / b;
        setLastResult(result);
        return lastResult;
    }
    public double power(double base, double exponent) {
        double result = Math.pow(base,exponent);
        setLastResult(result);
        return lastResult;
    }
public double squareRoot(double value){
    if (value <0 ) {
        System.out.println("Cannot take square root of a negative number.");
    }
    else {
        double result = Math.sqrt(value);
        setLastResult(result);
        return lastResult;
    }
    return lastResult;
}
    public double  sine(double angleInDegrees){
        double radiansAngle = Math.toRadians(angleInDegrees);
        double result = Math.sin(radiansAngle);
        setLastResult(result);
        return lastResult;
    }
    public double cosine(double angleInDegrees){
        double radiansAngle = Math.toRadians(angleInDegrees);
        double result = Math.cos(radiansAngle);
        setLastResult(result);
        return lastResult;}
    public double tangent(double angleInDegrees){
        double radiansAngle = Math.toRadians(angleInDegrees);
        double result = Math.tan(radiansAngle);
        setLastResult(result);
        return lastResult;
    }
    public double logarithm(double value){
        if (value <0 ) {
            System.out.println("Cannot compute logarithm of zero or negative numbers");
        }
        else {
        double result = Math.log10(value);
        setLastResult(result);
        return lastResult; }
        return lastResult;
    }
    public double naturalLog(double value){
        if (value<=0 ){
            System.out.println("Cannot compute natural log of zero or negative numbers.");
        }
        else {
            double result = Math.log(value);
            setLastResult(result);
            return lastResult; }
        return lastResult;
        }
    }


