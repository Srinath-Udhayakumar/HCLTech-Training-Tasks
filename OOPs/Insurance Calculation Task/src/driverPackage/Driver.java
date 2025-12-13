package driverPackage;
import insurance_bean.Insurance;
import insurance_bean.LifeInsurance;
import insurance_bean.MotorInsurance;

import java.util.*;

public class Driver {

    public double addPolicy(Insurance ins, int opt){
        switch (opt){
            case 1:
                return ins.calculatePremium();
            case 2:
                return ins.calculatePremium();
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Insurance Number");
        String iNo = scan.next();
        scan.nextLine(); // clear buffer
        System.out.println("Enter Insurance Name");
        String iName = scan.nextLine();
        System.out.println("Enter Amount Covered");
        double amtCov = scan.nextDouble();
        Insurance ins;
        Driver obj = new Driver();
        System.out.println("Enter 1 for Life Insurance || Enter 2 for Motor Insurance");
        int enter = scan.nextInt();
        switch (enter){
            case 1:
                System.out.println("This is a Life Insurance");
                System.out.println("Please enter Policy Term");
                int pTerm = scan.nextInt();
                System.out.println("Please enter Benefit Percentage");
                float benPercent = scan.nextFloat();
                ins = new LifeInsurance(iNo, iName, amtCov, pTerm, benPercent);
                System.out.println("Calculated Premium "+obj.addPolicy(ins,enter));
                break;
            case 2:
                System.out.println("This is a Motor Insurance");
                System.out.println("Please enter Depreciation Percentage");
                float depPercent = scan.nextFloat();
                ins = new MotorInsurance(iNo, iName, amtCov, 0,depPercent);
                System.out.println("Calculated Premium "+obj.addPolicy(ins,enter));
                break;
            default:
                System.out.println("Please enter either 1 or 2");
                break;
        }
        scan.close();
    }
}
