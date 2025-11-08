using System;

public abstract class Salesperson
{
    public string FirstName { get; set; }
    public string LastName { get; set; }

    protected Salesperson(string firstName, string lastName)
    {
        FirstName = firstName;
        LastName = lastName;
    }

    public string GetFullName()
    {
        return $"{FirstName} {LastName}";
    }
}

public interface ISellable
{
    void SalesSpeech();
    void MakeSale(int amount);
}

public class RealEstateSalesperson : Salesperson, ISellable
{
    public int TotalValueSold { get; private set; }
    public double TotalCommissionEarned { get; private set; }
    private readonly double commissionRate;

    public RealEstateSalesperson(string firstName, string lastName, double commissionRate)
        : base(firstName, lastName)
    {
        this.commissionRate = commissionRate;
        TotalValueSold = 0;
        TotalCommissionEarned = 0;
    }

    public void SalesSpeech()
    {
        Console.WriteLine($"{GetFullName()}: Invest in your dreams. Real estate is real, and it's the right time to buy!");
    }

    public void MakeSale(int saleValue)
    {
        TotalValueSold += saleValue;
        TotalCommissionEarned += saleValue * commissionRate / 100;
    }
}

public class GirlScout : Salesperson, ISellable
{
    public int BoxesSold { get; private set; }

    public GirlScout(string firstName, string lastName) : base(firstName, lastName)
    {
        BoxesSold = 0;
    }

    public void SalesSpeech()
    {
        Console.WriteLine($"{GetFullName()}: Support your local Girl Scouts and enjoy delicious cookies!");
    }

    public void MakeSale(int boxes)
    {
        BoxesSold += boxes;
    }
}

class SalespersonDemo
{
    static void Main(string[] args)
    {
        RealEstateSalesperson realEstateSalesperson = new RealEstateSalesperson("John", "Doe", 3.5);
        GirlScout girlScout = new GirlScout("Jane", "Doe");

        realEstateSalesperson.SalesSpeech();
        realEstateSalesperson.MakeSale(200000);
        realEstateSalesperson.MakeSale(350000);
        Console.WriteLine($"Total Value Sold: {realEstateSalesperson.TotalValueSold}, Total Commission Earned: {realEstateSalesperson.TotalCommissionEarned}");

        girlScout.SalesSpeech();
        girlScout.MakeSale(50);
        girlScout.MakeSale(30);
        Console.WriteLine($"Total Boxes Sold: {girlScout.BoxesSold}");
    }
}
