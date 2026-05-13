import com.inn.Calculator;
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {

    @Test
    public void testAdd() {
        Calculator calc = new Calculator();
        assertEquals("加法错误", 5, calc.add(2, 3));
        assertEquals("加法错误", 0, calc.add(-1, 1));
        assertEquals("加法错误", -5, calc.add(-2, -3));
    }

    @Test
    public void testSubtract() {
        Calculator calc = new Calculator();
        assertEquals("减法错误", 2, calc.subtract(5, 3));
        assertEquals("减法错误", -2, calc.subtract(1, 3));
        assertEquals("减法错误", 0, calc.subtract(5, 5));
    }

    @Test
    public void testMultiply() {
        Calculator calc = new Calculator();
        assertEquals("乘法错误", 6, calc.multiply(2, 3));
        assertEquals("乘法错误", 0, calc.multiply(5, 0));
        assertEquals("乘法错误", -6, calc.multiply(-2, 3));
    }
}