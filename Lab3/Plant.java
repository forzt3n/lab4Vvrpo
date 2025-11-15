package plants;

public abstract class Plant
{
    private String name;
    private double height;
    private int lifespan;

    public Plant(String name, double height, int lifespan)
    {
        this.name = name;
        this.height = height;
        this.lifespan = lifespan;
    }

    public String getName()
    {
        return name;
    }

    public double getHeight()
    {
        return height;
    }

    public int getLifespan()
    {
        return lifespan;
    }

    @Override
    public String toString()
    {
        return "Название: " + name + ", Высота: " + height + " м, Жизнь: " + lifespan + " лет";
    }
}