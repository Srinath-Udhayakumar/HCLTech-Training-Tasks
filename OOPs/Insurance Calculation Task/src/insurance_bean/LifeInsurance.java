package insurance_bean;

public class LifeInsurance extends Insurance{
    private int policyTerm;
    private float benefitPercent;

    public LifeInsurance() {

    }

    public LifeInsurance(String insuranceNo, String insuranceName, double amountCovered, int policyTerm, float benefitPercent) {
        super(insuranceNo, insuranceName, amountCovered);
        this.policyTerm = policyTerm;
        this.benefitPercent = benefitPercent;
    }

    public int getPolicyTerm() {return policyTerm;}
    public void setPolicyTerm(int policyTerm) {this.policyTerm = policyTerm;}

    public float getBenefitPercent() {return benefitPercent;}
    public void setBenefitPercent(float benefitPercent) {this.benefitPercent = benefitPercent;}

    @Override
    public double calculatePremium(){
        return (getAmountCovered()-((getAmountCovered()*benefitPercent)/100))/policyTerm;
    }
    @Override
    public String toString() {
        return super.toString()+"\n"+"LifeInsurance{" +
                "policyTerm=" + policyTerm +
                ", benefitPercent=" + benefitPercent +
                '}';
    }
}
