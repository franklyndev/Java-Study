package heranca.polimorfismo.abstracts.fixation.exercise.entities;

public class CompanyPerson extends Person{

    private int employeeNumber;

    public CompanyPerson(String name, Double annualIncome, int employeeNumber) {
        super(name, annualIncome);
        this.employeeNumber = employeeNumber;
    }

    @Override
    public Double calculateTax() {
        double tax = 0.0;
        if(employeeNumber > 10){
            tax = getAnnualIncome() * 0.14;
        } else {
            tax = getAnnualIncome() * 0.16;
        }
        return tax;
    }
}
