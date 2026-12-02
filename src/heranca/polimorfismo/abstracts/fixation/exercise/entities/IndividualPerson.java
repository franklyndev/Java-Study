package heranca.polimorfismo.abstracts.fixation.exercise.entities;

public class IndividualPerson extends Person{

    private Double healthSpents;

    public IndividualPerson(String name, Double annualIncome, Double healthSpents) {
        super(name, annualIncome);
        this.healthSpents = healthSpents;
    }

    @Override
    public Double calculateTax() {
        double tax = 0.0;
        if(getAnnualIncome() < 20000.00) {
            tax = getAnnualIncome() * 0.15;
        } else {
            tax = getAnnualIncome() * 0.25;
        }
        if(healthSpents > 0) {
            tax -= healthSpents * 0.5;
        }
        return tax;
    }
}
