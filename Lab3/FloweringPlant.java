package plants;

public class FloweringPlant extends Plant
{
    private int floweringDuration;

    public FloweringPlant(String name, double height, int lifespan, int floweringDuration)
    {
        super(name, height, lifespan);
        this.floweringDuration = floweringDuration;
    }

    public int getFloweringDuration()
    {
        return floweringDuration;
    }

    @Override
    public String toString()
    {
        return super.toString() + ", Цветение: " + floweringDuration + " месяцев";
    }
}