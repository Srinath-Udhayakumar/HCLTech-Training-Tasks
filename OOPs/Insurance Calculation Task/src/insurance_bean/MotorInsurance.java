package insurance_bean;

public class MotorInsurance extends Insurance{
    private double idv;
    private float depPercent;

    public MotorInsurance() {

    }

    public MotorInsurance(String insuranceNo, String insuranceName, double amountCovered, double idv, float depPercent) {
        super(insuranceNo, insuranceName, amountCovered);
        this.idv = idv;
        this.depPercent = depPercent;
    }

    public double getIdv() {return idv;}
    public void setIdv(double idv) {this.idv = idv;}

    public float getDepPercent() {return depPercent;}
    public void setDepPercent(float depPercent) {this.depPercent = depPercent;}

    @Override
    public double calculatePremium(){
        double idv = (getAmountCovered()-((getAmountCovered()*depPercent)/100));
        return (idv*3)/100;
    }
    @Override
    public String toString() {
        return super.toString()+"\n"+"MotorInsurance{" +
                "idv=" + idv +
                ", depPercent=" + depPercent +
                '}';
    }
}
