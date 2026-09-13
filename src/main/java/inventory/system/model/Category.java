package inventory.system.model;

public record Category(String id, String name)
{
    @Override
    public String id()
    {
        return id;
    }

    @Override
    public String name()
    {
        return name;
    }

    @Override
    public String toString() {
        return "%s - %s".formatted(id, name);
    }
}
