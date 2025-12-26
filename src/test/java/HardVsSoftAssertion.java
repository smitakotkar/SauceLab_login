import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertion extends Setup
{
    @Test
   public void testHardAsseration()
 {
     System.out.println("testing...");
     System.out.println(" Automation testing");
     Assert.assertEquals(1, 1);

     System.out.println(" testing..*****.");
     System.out.println("Automation testing");
   }
}

/*@Test

    public void testSoftAssertion()
    {
        System.out.println("Soft testing...");
        System.out.println(" Soft Automation testing");

        SoftAssert sa=new SoftAssert();
        sa.assertEquals("profile","homepage");

        System.out.println("Soft testing..*****.");
        System.out.println("Soft Automation testing*****");
         sa.assertAll();
    }
}*/